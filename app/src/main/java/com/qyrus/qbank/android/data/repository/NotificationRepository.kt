package com.qyrus.qbank.android.data.repository

import com.qyrus.qbank.android.data.mock.MockDataSource
import com.qyrus.qbank.android.data.model.Notification

class NotificationRepository {
    fun getNotifications(): List<Notification> = MockDataSource.notifications
}
