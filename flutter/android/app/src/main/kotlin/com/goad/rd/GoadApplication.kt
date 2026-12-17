package com.goad.rd

import android.app.Application
import android.util.Log
import com.goad.rd.bridge.GoadNative

class GoadApplication : Application() {
    internal val documentStorage by lazy { GoadDocumentStorage(this) }

    @androidx.annotation.Keep
    fun rustDocumentStorage(request: String): String = documentStorage.request(request)

    companion object {
        private const val TAG = "GoadApplication"
    }

    override fun onCreate() {
        super.onCreate()
        Log.d(TAG, "App start")
        GoadNative.onAppStart(applicationContext)
    }
}
