package com.example.lib

import android.util.Log

object LogUtils {

    private const val TAG = "LogUtils"

    fun log(msg: String) {
        Log.d(TAG, msg)
    }

}