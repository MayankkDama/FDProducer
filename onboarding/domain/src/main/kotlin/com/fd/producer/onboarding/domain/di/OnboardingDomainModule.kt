package com.fd.producer.onboarding.domain.di

import com.fd.producer.onboarding.domain.interactor.AcceptTerms
import com.fd.producer.onboarding.domain.interactor.AcceptTermsImpl
import com.fd.producer.onboarding.domain.interactor.CheckTermsCurrent
import com.fd.producer.onboarding.domain.interactor.CheckTermsCurrentImpl
import com.fd.producer.onboarding.domain.interactor.GenerateOtc
import com.fd.producer.onboarding.domain.interactor.GenerateOtcImpl
import com.fd.producer.onboarding.domain.interactor.GetCustomerProperties
import com.fd.producer.onboarding.domain.interactor.GetCustomerPropertiesImpl
import com.fd.producer.onboarding.domain.interactor.IsSessionValid
import com.fd.producer.onboarding.domain.interactor.IsSessionValidImpl
import com.fd.producer.onboarding.domain.interactor.LoginWithOtc
import com.fd.producer.onboarding.domain.interactor.LoginWithOtcImpl
import com.fd.producer.onboarding.domain.interactor.LogoutUser
import com.fd.producer.onboarding.domain.interactor.LogoutUserImpl
import com.fd.producer.onboarding.domain.interactor.RefreshAuthToken
import com.fd.producer.onboarding.domain.interactor.RefreshAuthTokenImpl
import com.fd.producer.onboarding.domain.interactor.RegisterDevice
import com.fd.producer.onboarding.domain.interactor.RegisterDeviceImpl
import com.fd.producer.onboarding.domain.interactor.RequestOtp
import com.fd.producer.onboarding.domain.interactor.RequestOtpImpl
import com.fd.producer.onboarding.domain.interactor.ResolveDeploymentUrl
import com.fd.producer.onboarding.domain.interactor.ResolveDeploymentUrlImpl
import com.fd.producer.onboarding.domain.interactor.ValidateDevice
import com.fd.producer.onboarding.domain.interactor.ValidateDeviceImpl
import com.fd.producer.onboarding.domain.interactor.VerifyOtp
import com.fd.producer.onboarding.domain.interactor.VerifyOtpImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal abstract class OnboardingDomainModule {

    @Binds
    internal abstract fun bindIsSessionValid(
        isSessionValidImpl: IsSessionValidImpl,
    ): IsSessionValid

    @Binds
    internal abstract fun bindRequestOtp(
        requestOtpImpl: RequestOtpImpl,
    ): RequestOtp

    @Binds
    internal abstract fun bindVerifyOtp(
        verifyOtpImpl: VerifyOtpImpl,
    ): VerifyOtp

    @Binds
    internal abstract fun bindResolveDeploymentUrl(
        resolveDeploymentUrlImpl: ResolveDeploymentUrlImpl,
    ): ResolveDeploymentUrl

    @Binds
    internal abstract fun bindGenerateOtc(
        generateOtcImpl: GenerateOtcImpl,
    ): GenerateOtc

    @Binds
    internal abstract fun bindLoginWithOtc(
        loginWithOtcImpl: LoginWithOtcImpl,
    ): LoginWithOtc

    @Binds
    internal abstract fun bindRefreshAuthToken(
        refreshAuthTokenImpl: RefreshAuthTokenImpl,
    ): RefreshAuthToken

    @Binds
    internal abstract fun bindGetCustomerProperties(
        getCustomerPropertiesImpl: GetCustomerPropertiesImpl,
    ): GetCustomerProperties

    @Binds
    internal abstract fun bindRegisterDevice(
        registerDeviceImpl: RegisterDeviceImpl,
    ): RegisterDevice

    @Binds
    internal abstract fun bindValidateDevice(
        validateDeviceImpl: ValidateDeviceImpl,
    ): ValidateDevice

    @Binds
    internal abstract fun bindCheckTermsCurrent(
        checkTermsCurrentImpl: CheckTermsCurrentImpl,
    ): CheckTermsCurrent

    @Binds
    internal abstract fun bindAcceptTerms(
        acceptTermsImpl: AcceptTermsImpl,
    ): AcceptTerms

    @Binds
    internal abstract fun bindLogoutUser(
        logoutUserImpl: LogoutUserImpl,
    ): LogoutUser
}
