package com.fd.producer.common.ui.validation

import androidx.core.util.PatternsCompat
import java.util.regex.Pattern

private object ValidationConstants {
    const val PHONE_NUMBER_DIGIT_COUNT = 10
}

/** Validation rules for text fields (Required, Email, MinValue, PhoneNumber, etc.). */
sealed class Validation(
    val message: String,
) {
    abstract fun validate(input: String): Boolean

    class Required(message: String) : Validation(message) {
        override fun validate(input: String): Boolean {
            return input.isNotEmpty()
        }
    }

    class Email(message: String) : Validation(message) {
        override fun validate(input: String): Boolean {
            return Pattern.matches(PatternsCompat.EMAIL_ADDRESS.pattern(), input)
        }
    }

    class PhoneNumber(message: String) : Validation(message) {
        override fun validate(input: String): Boolean {
            val digitsOnly = input.replace(Regex("[^0-9]"), "")
            return digitsOnly.length == ValidationConstants.PHONE_NUMBER_DIGIT_COUNT
        }
    }

    class CustomMessage(customMessage: String) :
        Validation(customMessage) {
        override fun validate(input: String): Boolean {
            return false
        }
    }
}
