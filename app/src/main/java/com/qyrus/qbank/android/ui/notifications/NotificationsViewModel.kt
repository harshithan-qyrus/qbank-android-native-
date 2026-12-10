package com.qyrus.qbank.android.ui.notifications

import androidx.lifecycle.ViewModel
import com.qyrus.qbank.android.data.model.Notification
import com.qyrus.qbank.android.data.repository.NotificationRepository

class NotificationsViewModel(private val repository: NotificationRepository) : ViewModel() {
    val notifications: List<Notification> = repository.getNotifications()
}
