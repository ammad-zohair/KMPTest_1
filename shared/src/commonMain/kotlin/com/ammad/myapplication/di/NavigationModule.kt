package com.ammad.myapplication.di

import com.ammad.myapplication.DashboardScreen
import com.ammad.myapplication.LoginScreen
import com.ammad.myapplication.navigation.Navigator
import com.ammad.myapplication.navigation.Screen
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.dsl.module
import org.koin.dsl.navigation3.navigation

@OptIn(KoinExperimentalAPI::class)
val navigationModule = module {
    single { Navigator(startDestination = Screen.Login) }

    navigation<Screen.Login> {
        LoginScreen()
    }
    navigation<Screen.Dashboard> {
        DashboardScreen()
    }

}