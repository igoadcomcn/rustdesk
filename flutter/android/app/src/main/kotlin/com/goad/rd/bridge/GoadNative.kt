// ffi.kt

package com.goad.rd.bridge

import android.content.Context
import java.nio.ByteBuffer

import com.goad.rd.GoadClipboardManager

object GoadNative {
    init {
        System.loadLibrary("rustdesk")
    }

    external fun init(ctx: Context)
    external fun onAppStart(ctx: Context)
    external fun setClipboardManager(clipboardManager: GoadClipboardManager)
    external fun onAudioFrameUpdate(buf: ByteBuffer)
    external fun translateLocale(localeName: String, input: String): String
    external fun closeAllSessions()
    external fun setFrameRawEnable(name: String, value: Boolean)
    external fun setCodecInfo(info: String)
    external fun getLocalOption(key: String): String
    external fun onClipboardUpdate(clips: ByteBuffer)
    external fun setDocumentLogsEnabled(enabled: Boolean)
}
