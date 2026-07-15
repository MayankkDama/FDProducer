package com.fd.producer.common.ui.validation

import androidx.annotation.StringRes
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf

/** Text field state with label, input, validations. */
data class TextFieldStateRes(
    @StringRes
    val label: Int,
    @StringRes
    val placeholder: Int = label,
    val input: MutableState<String> = mutableStateOf(""),
    val inputId: MutableState<String> = mutableStateOf(""),
    val validations: MutableList<Validation> = mutableListOf(),
    val currentValidation: MutableState<Validation?> = mutableStateOf(null),
    var shouldValidate: Boolean = false,
) {
    fun validateAll(force: Boolean = false) {
        currentValidation.value = null
        if (shouldValidate || force) {
            currentValidation.value = validations.filter {
                (it is Validation.CustomMessage).not()
            }.firstOrNull {
                it.validate(input.value).not()
            }
        }
    }
}
