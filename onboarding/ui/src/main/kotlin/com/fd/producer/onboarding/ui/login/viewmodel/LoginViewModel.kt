package com.fd.producer.onboarding.ui.login.viewmodel

import androidx.lifecycle.viewModelScope
import com.fd.producer.common.ui.state.UiState
import com.fd.producer.common.ui.viewmodel.UiStateBaseViewModel
import com.fd.producer.onboarding.domain.interactor.CheckTermsCurrent
import com.fd.producer.onboarding.domain.interactor.CustomerPropertiesParams
import com.fd.producer.onboarding.domain.interactor.GenerateOtc
import com.fd.producer.onboarding.domain.interactor.GetCustomerProperties
import com.fd.producer.onboarding.domain.interactor.IsSessionValid
import com.fd.producer.onboarding.domain.interactor.LoginWithOtc
import com.fd.producer.onboarding.domain.interactor.RegisterDevice
import com.fd.producer.onboarding.domain.interactor.RequestOtp
import com.fd.producer.onboarding.domain.interactor.ResolveDeploymentUrl
import com.fd.producer.onboarding.domain.interactor.ResolveDeploymentUrlParams
import com.fd.producer.onboarding.domain.interactor.ValidateDevice
import com.fd.producer.onboarding.domain.interactor.VerifyOtp
import com.fd.producer.onboarding.domain.model.LoginSession
import com.fd.producer.onboarding.domain.model.LoginStatus
import com.fd.producer.onboarding.domain.model.OtpResult
import com.fd.producer.onboarding.domain.model.PhoneResult
import com.fd.producer.onboarding.domain.params.LoginParams
import com.fd.producer.onboarding.domain.params.OtpParams
import com.fd.producer.onboarding.domain.params.RegisterDeviceParams
import com.fd.producer.onboarding.domain.params.TermsParams
import com.fd.producer.onboarding.domain.params.ValidateDeviceParams
import com.fd.producer.onboarding.ui.R
import com.fd.producer.onboarding.ui.login.util.PhoneNumberUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException
import com.fd.producer.common.ui.R as CommonUiR

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val isSessionValid: IsSessionValid,
    private val requestOtp: RequestOtp,
    private val verifyOtp: VerifyOtp,
    // Live auth interactors — used when USE_LIVE_AUTH_APIS is true.
    private val resolveDeploymentUrl: ResolveDeploymentUrl,
    private val generateOtc: GenerateOtc,
    private val loginWithOtc: LoginWithOtc,
    private val getCustomerProperties: GetCustomerProperties,
    private val registerDevice: RegisterDevice,
    private val validateDevice: ValidateDevice,
    private val checkTermsCurrent: CheckTermsCurrent,
) : UiStateBaseViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    private val _sessionState = MutableStateFlow<UiState<Boolean>>(UiState.Loading())
    val sessionState = _sessionState.asStateFlow()

    private val _requestOtpState = MutableStateFlow<UiState<Unit>>(UiState.Idle())
    val requestOtpState = _requestOtpState.asStateFlow()

    private val _verifyOtpState = MutableStateFlow<UiState<Unit>>(UiState.Idle())
    val verifyOtpState = _verifyOtpState.asStateFlow()

    private var resendCountdownJob: Job? = null

    init {
        checkSession()
    }

    fun handleEvent(event: Events) {
        when (event) {
            is Events.OnPhoneChanged -> onPhoneChanged(event.phoneNumber)
            is Events.OnOtpChanged -> onOtpChanged(event.otpValue)
            Events.OnBackToPhone -> onBackToPhone()
            Events.OnRequestOtp -> onRequestOtp()
            Events.OnVerifyOtp -> onVerifyOtp()
            Events.OnResendOtp -> onResendOtp()
            Events.OnResetRequestOtpState -> resetRequestOtpState()
            Events.OnResetVerifyOtpState -> resetVerifyOtpState()
        }
    }

    private fun onPhoneChanged(phoneNumber: String) {
        _uiState.update { currentState ->
            currentState.copy(
                phoneNumber = PhoneNumberUtils.sanitizePhoneNumber(phoneNumber),
                phoneError = null,
            )
        }
    }

    private fun onOtpChanged(otpValue: String) {
        val sanitizedOtp = PhoneNumberUtils.sanitizeOtp(otpValue)
        _uiState.update { currentState ->
            currentState.copy(
                otpDigits = sanitizedOtp.toOtpDigits(),
                otpError = null,
            )
        }
    }

    private fun onBackToPhone() {
        resendCountdownJob?.cancel()
        resetRequestOtpState()
        resetVerifyOtpState()
        _uiState.update { currentState ->
            currentState.copy(
                otpDigits = emptyOtpDigits(),
                otpError = null,
                resendCountdownSeconds = 0,
                canResendOtp = false,
            )
        }
    }

    private fun onRequestOtp() {
        val phoneNumber = _uiState.value.phoneNumber
        if (PhoneNumberUtils.isValidPhoneNumber(phoneNumber).not()) {
            _uiState.update { it.copy(phoneError = INVALID_PHONE_MESSAGE) }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(phoneError = null) }
            _requestOtpState.value = UiState.Loading()

            if (USE_LIVE_AUTH_APIS) {
                requestOtpLive(phoneNumber)
            } else {
                requestOtpDemo(phoneNumber)
            }
        }
    }

    private fun onVerifyOtp() {
        val currentState = _uiState.value
        val otp = currentState.otpDigits.joinToString(separator = "")

        if (otp.length != PhoneNumberUtils.OTP_LENGTH) {
            _uiState.update { it.copy(otpError = INVALID_OTP_LENGTH_MESSAGE) }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(otpError = null) }
            _verifyOtpState.value = UiState.Loading()

            if (USE_LIVE_AUTH_APIS) {
                verifyOtpLive(
                    phoneNumber = currentState.phoneNumber,
                    otp = otp,
                )
            } else {
                verifyOtpDemo(
                    phoneNumber = currentState.phoneNumber,
                    otp = otp,
                )
            }
        }
    }

    private fun onResendOtp() {
        val currentState = _uiState.value
        if (currentState.canResendOtp.not()) return
        onRequestOtp()
    }

    // region Demo stubs (active while USE_LIVE_AUTH_APIS = false)

    private suspend fun requestOtpDemo(phoneNumber: String) {
        handleApiCall(
            apiCall = { requestOtp(phoneNumber) },
            onSuccess = { result ->
                when (result) {
                    PhoneResult.Success -> {
                        _uiState.update {
                            it.copy(otpDigits = emptyOtpDigits(), otpError = null)
                        }
                        startResendCountdown()
                        _requestOtpState.value = UiState.Success(Unit)
                    }

                    is PhoneResult.Error -> {
                        _requestOtpState.value = UiState.Failure(
                            messagesResource = R.string.login_phone_not_found_error,
                        )
                    }
                }
            },
            onNoInternet = {
                _requestOtpState.value = UiState.Failure(
                    messagesResource = CommonUiR.string.no_internet_message,
                )
            },
            onGenericError = {
                _requestOtpState.value = UiState.Failure(
                    messagesResource = R.string.login_unable_to_send_code,
                )
            },
        )
    }

    private suspend fun verifyOtpDemo(
        phoneNumber: String,
        otp: String,
    ) {
        handleApiCall(
            apiCall = {
                verifyOtp(OtpParams(phoneNumber = phoneNumber, otp = otp))
            },
            onSuccess = { result ->
                when (result) {
                    is OtpResult.Success -> {
                        _verifyOtpState.value = UiState.Success(Unit)
                    }

                    is OtpResult.Error -> {
                        _verifyOtpState.value = UiState.Idle()
                        _uiState.update { it.copy(otpError = result.message) }
                    }
                }
            },
            onNoInternet = {
                _verifyOtpState.value = UiState.Failure(
                    messagesResource = CommonUiR.string.no_internet_message,
                )
            },
            onGenericError = {
                _verifyOtpState.value = UiState.Failure(
                    messagesResource = R.string.login_unable_to_verify_code,
                )
            },
        )
    }

    // endregion

    // region Live auth APIs (flip USE_LIVE_AUTH_APIS to true when backend is ready)

    /**
     * Live GenerateOTC path.
     * Optional: resolveDeploymentUrl first if orchestration base URL must be refreshed.
     */
    private suspend fun requestOtpLive(phoneNumber: String) {
        handleApiCall(
            apiCall = {
                // Resolve/cache API base URL (Retrofit still uses placeholder host until
                // a dynamic base-URL interceptor is wired to SessionPreferences).
                resolveDeploymentUrl(
                    ResolveDeploymentUrlParams(
                        appVersion = LIVE_APP_VERSION,
                        environment = LIVE_ENVIRONMENT,
                    ),
                )
                generateOtc(phoneNumber)
            },
            onSuccess = { result ->
                when (result) {
                    PhoneResult.Success -> {
                        _uiState.update {
                            it.copy(otpDigits = emptyOtpDigits(), otpError = null)
                        }
                        startResendCountdown()
                        _requestOtpState.value = UiState.Success(Unit)
                    }

                    is PhoneResult.Error -> {
                        _requestOtpState.value = UiState.Failure(
                            messagesResource = R.string.login_phone_not_found_error,
                        )
                    }
                }
            },
            onNoInternet = {
                _requestOtpState.value = UiState.Failure(
                    messagesResource = CommonUiR.string.no_internet_message,
                )
            },
            onApiError = {
                _requestOtpState.value = UiState.Failure(
                    messagesResource = R.string.login_unable_to_send_code,
                )
            },
            onGenericError = {
                _requestOtpState.value = UiState.Failure(
                    messagesResource = R.string.login_unable_to_send_code,
                )
            },
        )
    }

    /**
     * Live login orchestration after OTC:
     * ScoularLogin → status handling → RegisterDevice (R) → Properties → ValidateDevice → T&C check.
     * Status M takeover dialog UI is not in this pass — treated as blocked with error message.
     */
    private suspend fun verifyOtpLive(
        phoneNumber: String,
        otp: String,
    ) {
        handleApiCall(
            apiCall = {
                val session = loginWithOtc(
                    LoginParams(
                        phoneNumber = phoneNumber,
                        otp = otp,
                        // FCM token placeholder until Firebase Messaging is integrated.
                        fcmToken = "",
                    ),
                )
                completeLivePostLogin(session)
            },
            onSuccess = { result ->
                when (result) {
                    LiveVerifyResult.Success -> {
                        _verifyOtpState.value = UiState.Success(Unit)
                    }

                    is LiveVerifyResult.InlineError -> {
                        _verifyOtpState.value = UiState.Idle()
                        _uiState.update { it.copy(otpError = result.message) }
                    }
                }
            },
            onNoInternet = {
                _verifyOtpState.value = UiState.Failure(
                    messagesResource = CommonUiR.string.no_internet_message,
                )
            },
            onApiError = {
                _verifyOtpState.value = UiState.Failure(
                    messagesResource = R.string.login_unable_to_verify_code,
                )
            },
            onGenericError = {
                _verifyOtpState.value = UiState.Failure(
                    messagesResource = R.string.login_unable_to_verify_code,
                )
            },
        )
    }

    private suspend fun completeLivePostLogin(session: LoginSession): LiveVerifyResult {
        return when (session.status) {
            LoginStatus.F -> LiveVerifyResult.InlineError(INVALID_OTP_LIVE_MESSAGE)
            LoginStatus.X -> LiveVerifyResult.InlineError(OTP_EXPIRED_MESSAGE)
            LoginStatus.N -> LiveVerifyResult.InlineError(DEVICE_BOUND_OTHER_USER_MESSAGE)
            LoginStatus.M -> LiveVerifyResult.InlineError(DEVICE_TAKEOVER_REQUIRED_MESSAGE)
            LoginStatus.UNKNOWN -> LiveVerifyResult.InlineError(UNABLE_TO_VERIFY_LIVE_MESSAGE)
            LoginStatus.S,
            LoginStatus.R,
            -> {
                if (session.status == LoginStatus.R && session.accessToken.isNotBlank()) {
                    registerDevice(
                        RegisterDeviceParams(
                            userId = session.customerId,
                            fcmToken = "",
                            deviceModel = android.os.Build.MODEL,
                            deviceOs = "Android ${android.os.Build.VERSION.RELEASE}",
                            accessToken = session.accessToken,
                        ),
                    )
                }

                if (session.customerId.isNotBlank() && session.accessToken.isNotBlank()) {
                    getCustomerProperties(
                        CustomerPropertiesParams(
                            customerId = session.customerId,
                            accessToken = session.accessToken,
                        ),
                    )
                    validateDevice(
                        ValidateDeviceParams(
                            customerId = session.customerId,
                            accessToken = session.accessToken,
                        ),
                    )
                    // T&C gate UI comes later; API check is wired for readiness.
                    checkTermsCurrent(
                        TermsParams(
                            userId = session.customerId,
                            version = "0",
                            accessToken = session.accessToken,
                        ),
                    )
                }
                LiveVerifyResult.Success
            }
        }
    }

    // endregion

    fun resetRequestOtpState() {
        _requestOtpState.value = UiState.Idle()
    }

    fun resetVerifyOtpState() {
        _verifyOtpState.value = UiState.Idle()
    }

    private fun checkSession() {
        viewModelScope.launch {
            try {
                _sessionState.value = UiState.Success(isSessionValid())
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                _sessionState.value = UiState.Success(false)
            }
        }
    }

    private fun startResendCountdown() {
        resendCountdownJob?.cancel()
        resendCountdownJob = viewModelScope.launch {
            _uiState.update {
                it.copy(canResendOtp = false, resendCountdownSeconds = RESEND_COOLDOWN_SECONDS)
            }

            for (secondsRemaining in RESEND_COOLDOWN_SECONDS downTo 1) {
                _uiState.update { it.copy(resendCountdownSeconds = secondsRemaining) }
                delay(ONE_SECOND_DELAY)
            }

            _uiState.update { it.copy(resendCountdownSeconds = 0, canResendOtp = true) }
        }
    }

    private companion object {
        /**
         * false = demo phone/OTP stubs (9999999999 / 1234).
         * true = live GenerateOTC + ScoularLogin + post-login auth APIs.
         */
        const val USE_LIVE_AUTH_APIS = false

        const val LIVE_APP_VERSION = "1.0.0"
        const val LIVE_ENVIRONMENT = "QA"
        const val RESEND_COOLDOWN_SECONDS = 60
        const val ONE_SECOND_DELAY = 1_000L
        const val INVALID_PHONE_MESSAGE = "Enter a valid 10-digit phone number."
        const val INVALID_OTP_LENGTH_MESSAGE = "Enter the 4-digit verification code."
        const val INVALID_OTP_LIVE_MESSAGE = "Invalid verification code."
        const val OTP_EXPIRED_MESSAGE = "Verification code expired."
        const val DEVICE_BOUND_OTHER_USER_MESSAGE =
            "This device is registered to another user."
        const val DEVICE_TAKEOVER_REQUIRED_MESSAGE =
            "Your account is active on another device. Takeover confirmation will be added next."
        const val UNABLE_TO_VERIFY_LIVE_MESSAGE = "Unable to verify the code right now."
    }

    private sealed interface LiveVerifyResult {
        data object Success : LiveVerifyResult
        data class InlineError(val message: String) : LiveVerifyResult
    }

    sealed class Events {
        data class OnPhoneChanged(val phoneNumber: String) : Events()
        data class OnOtpChanged(val otpValue: String) : Events()
        data object OnBackToPhone : Events()
        data object OnRequestOtp : Events()
        data object OnVerifyOtp : Events()
        data object OnResendOtp : Events()
        data object OnResetRequestOtpState : Events()
        data object OnResetVerifyOtpState : Events()
    }
}

data class LoginUiState(
    val phoneNumber: String = "",
    val phoneError: String? = null,
    val otpDigits: List<String> = emptyOtpDigits(),
    val otpError: String? = null,
    val resendCountdownSeconds: Int = 0,
    val canResendOtp: Boolean = false,
) {
    val isOtpComplete: Boolean
        get() = otpDigits.all(String::isNotEmpty)
}

private fun emptyOtpDigits(): List<String> = List(size = PhoneNumberUtils.OTP_LENGTH) { "" }

private fun String.toOtpDigits(): List<String> =
    List(size = PhoneNumberUtils.OTP_LENGTH) { index ->
        getOrNull(index)?.toString().orEmpty()
    }
