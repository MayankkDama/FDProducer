package com.fd.producer.common.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.fd.producer.common.utils.RemoteExceptions
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import kotlin.coroutines.cancellation.CancellationException

/**
 * Base ViewModel class for ViewModels that use the UiState pattern.
 * Provides common error handling utilities for API calls.
 *
 * Note: This assumes API calls use ApiRequest which converts
 * network exceptions (UnknownHostException, SocketTimeoutException) to [RemoteExceptions.NoInternet].
 * Fallback catches are included for cases where apiRequest might not be used.
 *
 */
@Suppress("UnnecessaryAbstractClass")
abstract class UiStateBaseViewModel : ViewModel() {

    /**
     * Helper function to handle common error handling pattern for API calls.
     * Executes the API call and handles errors consistently.
     *
     * Exception handling (catch order):
     * 1. [CancellationException] — rethrown for cooperative cancellation
     * 2. [RemoteExceptions.NoInternet] — invokes [onNoInternet]
     * 3. [RemoteExceptions.ApiError] — if cause is [CancellationException], rethrows cause; else if cause is a
     *    network exception, [onNoInternet]; else [onApiError] if non-null, otherwise [onGenericError]
     * 4. Any other [Exception] — if a network exception ([UnknownHostException], [SocketTimeoutException]),
     *    [onNoInternet]; else [onGenericError] if non-null
     *
     * @param T Success value type returned by [apiCall]
     * @param apiCall The suspend function that performs the API call
     * @param onSuccess Callback when the API call succeeds with a result
     * @param onNoInternet Callback when connectivity appears unavailable
     * @param onApiError Optional callback for [RemoteExceptions.ApiError] when not treated as no-internet
     * @param onGenericError Optional callback for non-network failures and as fallback when [onApiError] is null
     */
    @Suppress("TooGenericExceptionCaught", "SwallowedException")
    protected suspend fun <T> handleApiCall(
        apiCall: suspend () -> T,
        onSuccess: (T) -> Unit,
        onNoInternet: () -> Unit,
        onApiError: (() -> Unit)? = null,
        onGenericError: (() -> Unit)? = null,
    ) {
        try {
            val result = apiCall()
            onSuccess(result)
        } catch (e: CancellationException) {
            // Re-throw to propagate cancellation - required for cooperative cancellation
            throw e
        } catch (_: RemoteExceptions.NoInternet) {
            // apiRequest converts UnknownHostException/SocketTimeoutException to NoInternet
            onNoInternet()
        } catch (e: RemoteExceptions.ApiError) {
            if (e.cause !is CancellationException) {
                // Check if ApiError wraps a network exception (defensive check)
                if (isNetworkException(e.cause)) {
                    onNoInternet()
                } else {
                    onApiError?.invoke() ?: onGenericError?.invoke()
                }
            } else {
                // Re-throw wrapped CancellationException for cooperative cancellation.
                // ApiError wrapper is intentionally discarded; only the cause propagates.
                throw (e.cause as CancellationException)
            }
        } catch (e: Exception) {
            // Fallback: handle network exceptions directly (in case apiRequest isn't used)
            if (isNetworkException(e)) {
                onNoInternet()
            } else {
                onGenericError?.invoke()
            }
        }
    }

    /**
     * Checks if the given throwable is a network-related exception.
     * Used to identify network connectivity issues even when wrapped in other exceptions.
     */
    private fun isNetworkException(throwable: Throwable?): Boolean {
        return throwable is UnknownHostException || throwable is SocketTimeoutException
    }
}
