package com.fd.producer.common.ui.viewmodel

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/** Base ViewModel with separate alert state for transient dialogs or alerts. */
abstract class BaseViewModelAlertState<in Event, RenderState, AlertState> :
    BaseViewModel<Event, RenderState>() {

    private val _alertState = MutableStateFlow<ScreenState<AlertState>?>(null)
    val alertState: StateFlow<ScreenState<AlertState>?> = _alertState

    protected fun postAlertState(state: AlertState) {
        _alertState.value = ScreenState.Render(state)
    }

    protected fun postAlertLoadingState() {
        _alertState.value = ScreenState.Loading
    }
}
