package com.fd.producer.onboarding.ui.login.util

object PhoneNumberUtils {

    const val PHONE_NUMBER_LENGTH = 10
    const val OTP_LENGTH = 4

    private val PHONE_NUMBER_REGEX = Regex("^\\d{$PHONE_NUMBER_LENGTH}$")

    fun isValidPhoneNumber(phoneNumber: String): Boolean =
        phoneNumber.matches(PHONE_NUMBER_REGEX)

    fun sanitizePhoneNumber(input: String): String =
        input.filter(Char::isDigit).take(PHONE_NUMBER_LENGTH)

    fun sanitizeOtp(input: String): String =
        input.filter(Char::isDigit).take(OTP_LENGTH)

    fun maskPhoneNumber(phoneNumber: String): String =
        if (phoneNumber.length >= VISIBLE_MASK_DIGITS) {
            "$MASK_PREFIX${phoneNumber.takeLast(VISIBLE_MASK_DIGITS)}"
        } else {
            phoneNumber
        }

    fun sanitizeOtpDigit(input: String): String =
        input.filter(Char::isDigit).takeLast(1)

    private const val VISIBLE_MASK_DIGITS = 4
    private const val MASK_PREFIX = "******"
}
