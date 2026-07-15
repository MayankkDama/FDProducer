package com.fd.producer.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Application entry point with Hilt dependency injection.
 */
@HiltAndroidApp
class FieldDirectApplication : Application()
