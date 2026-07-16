package com.fd.producer.common.utils.di

import java.time.LocalDateTime
import java.time.OffsetDateTime
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.util.Locale

/**
 * Minimal generic date helpers for the base template.
 *
 * Keep this intentionally small. Feature modules can add richer, domain-specific date formatting
 * where needed instead of growing a shared catch-all utility file.
 */

/**
 * Parses a supported ISO date-time string into epoch milliseconds.
 *
 * Supports:
 * - `2026-07-15T13:25:00Z`
 * - `2026-07-15T13:25:00+05:30`
 * - `2026-07-15T13:25:00`
 */
fun parseIsoDateTimeToEpochMillis(input: String): Long? {
    val normalized = input.trim()
    if (normalized.isEmpty()) {
        return null
    }

    return runCatching {
        OffsetDateTime.parse(normalized, DateTimeFormatter.ISO_OFFSET_DATE_TIME)
            .toInstant()
            .toEpochMilli()
    }.getOrNull()
        ?: runCatching {
            LocalDateTime.parse(normalized, DateTimeFormatter.ISO_LOCAL_DATE_TIME)
                .toInstant(ZoneOffset.UTC)
                .toEpochMilli()
        }.getOrNull()
}

/**
 * Formats epoch milliseconds using the supplied pattern.
 */
fun formatEpochMillis(
    epochMillis: Long,
    pattern: String = "yyyy-MM-dd HH:mm",
    locale: Locale = Locale.US,
): String {
    return DateTimeFormatter.ofPattern(pattern, locale)
        .withZone(ZoneOffset.UTC)
        .format(java.time.Instant.ofEpochMilli(epochMillis))
}
