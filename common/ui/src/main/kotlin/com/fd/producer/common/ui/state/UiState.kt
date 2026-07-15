package com.fd.producer.common.ui.state

import androidx.annotation.StringRes

/** Sealed state for async UI: Idle, Loading, Success, Failure, NoInternet. */
sealed class UiState<T> {

    data class Idle<T>(
        val nothing: Nothing? = null,
    ) : UiState<T>()

    data class Loading<T>(
        val nothing: Nothing? = null,
    ) : UiState<T>()

    data class Success<T>(
        val data: T? = null,
    ) : UiState<T>() {

        private var isDataConsumed = false

        fun dataOneTime(): T? = if (isDataConsumed) {
            null
        } else {
            isDataConsumed = true
            data
        }
    }

    data class Failure<T>(
        @StringRes
        val messagesResource: Int? = null,
    ) : UiState<T>() {

        private var isMessageResConsumed = false

        @StringRes
        fun messagesResOneTime(): Int? = if (isMessageResConsumed) {
            null
        } else {
            isMessageResConsumed = true
            messagesResource
        }
    }

    data class NoInternet<T>(
        @StringRes
        val messagesResource: Int? = null,
    ) : UiState<T>() {

        private var isMessageResConsumed = false

        @StringRes
        fun messagesResOneTime(): Int? = if (isMessageResConsumed) {
            null
        } else {
            isMessageResConsumed = true
            messagesResource
        }
    }
}
