package com.fd.producer

private val operatingSystemName: String
    get() = System.getProperty("os.name").orEmpty().lowercase()

fun isLinuxOrMacOS(): Boolean {
    return operatingSystemName.contains("linux") || operatingSystemName.contains("mac")
}

fun isWindowsOS(): Boolean {
    return operatingSystemName.contains("windows")
}