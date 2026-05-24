package com.kazanamazim.pro.worker

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.*
import com.kazanamazim.pro.MainActivity
import com.kazanamazim.pro.data.AppDatabase
import kotlinx.coroutines.flow.firstOrNull
import java.util.concurrent.TimeUnit

class NotificationWorker(private val context: Context, workerParams: WorkerParameters) :
    CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        val database = AppDatabase.getDatabase(context).kazaDao()
        val kaza = database.getKaza().firstOrNull()
        
        if (kaza != null) {
            val totalKaza = kaza.sabah + kaza.ogle + kaza.ikindi + kaza.aksam + kaza.yatsi + kaza.vitir
            if (totalKaza > 0) {
                showNotification(totalKaza)
            }
        }
        return Result.success()
    }

    private fun showNotification(total: Int) {
        val channelId = "kaza_namazim_channel"
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Kaza Namazı Hatırlatıcı",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            manager.createNotificationChannel(channel)
        }

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val pendingIntent = PendingIntent.getActivity(
            context, 0, intent, PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(com.kazanamazim.pro.R.drawable.ic_mosque_notification)
            .setContentTitle("Kaza Namazı Hatırlatması")
            .setContentText("Hesapta $total adet kaza namazı borcunuz bulunuyor. Kılmaya gayret edelim!")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .build()

        manager.notify(1001, notification)
    }

    companion object {
        fun scheduleNotification(context: Context, repeatIntervalHours: Long) {
            val workManager = WorkManager.getInstance(context)
            workManager.cancelAllWorkByTag("kaza_notification")

            if (repeatIntervalHours <= 0) return

            val request = PeriodicWorkRequestBuilder<NotificationWorker>(repeatIntervalHours, TimeUnit.HOURS)
                .addTag("kaza_notification")
                .build()

            workManager.enqueueUniquePeriodicWork(
                "kaza_notification",
                ExistingPeriodicWorkPolicy.UPDATE,
                request
            )
        }
        
        fun cancelNotification(context: Context) {
            WorkManager.getInstance(context).cancelAllWorkByTag("kaza_notification")
        }
    }
}
