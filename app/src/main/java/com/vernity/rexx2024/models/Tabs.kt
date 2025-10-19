package com.vernity.rexx2024.models

import com.vernity.rexx2024.R
import com.vernity.rexx2024.activities.baseURL
import dev.hotwire.navigation.navigator.NavigatorConfiguration
import dev.hotwire.navigation.tabs.HotwireBottomTab

private val lms = HotwireBottomTab(
    title = "LMS",
    iconResId = android.R.drawable.ic_menu_today,
    configuration = NavigatorConfiguration(
        name = "LMS",
        navigatorHostId = R.id.lms_nav_host,
        startLocation = "$baseURL/lms"
    )
)

private val notifications = HotwireBottomTab(
    title = "Notifications",
    iconResId = android.R.drawable.ic_menu_my_calendar,
    configuration = NavigatorConfiguration(
        name = "notification",
        navigatorHostId = R.id.notifications_nav_host,
        startLocation = "$baseURL/notifications"
    )
)

val mainTabs = listOf(
    lms,
    notifications
)