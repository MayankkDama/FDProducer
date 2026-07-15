package com.fd.producer.common.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/** Base ViewModel with event handling and render state flow. */
abstract class BaseViewModel<in Event, RenderState> : ViewModel() {

    private val _state = MutableStateFlow<ScreenState<RenderState>?>(null)
    val state: StateFlow<ScreenState<RenderState>?> = _state

    protected fun postLoadingState() {
        _state.value = ScreenState.Loading
    }

    protected fun postState(state: RenderState) {
        _state.value = ScreenState.Render(state)
    }

    abstract fun handleEvent(event: Event)
}

/** Screen state: Loading or Render with data. */
sealed class ScreenState<out RenderState> {
    data object Loading : ScreenState<Nothing>()

    data class Render<RenderState>(
        val renderState: RenderState,
    ) : ScreenState<RenderState>()
}
