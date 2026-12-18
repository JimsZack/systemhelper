package com.securitycenter.systemhelper.service

import android.content.Context
import android.content.Intent
import android.provider.Settings
import com.securitycenter.systemhelper.core.notification.NotificationListenerService
import org.autojs.autojs.ui.main.drawer.ServiceItemHelper
import com.securitycenter.systemhelper.util.IntentUtils.startSafely

class NotificationService(override val context: Context) : ServiceItemHelper {

    override val isRunning: Boolean
        get() = NotificationListenerService.isNotificationListenerEnabled(context)

    override fun start(): Boolean = false.also { config() }

    override fun stop(): Boolean = false.also { config() }

    fun config() {
        Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS).startSafely(context)
    }

}