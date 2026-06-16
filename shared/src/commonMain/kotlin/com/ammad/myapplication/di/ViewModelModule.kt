package com.ammad.myapplication.di

import com.ammad.myapplication.presentation.addBook.AddBookViewModel
import com.ammad.myapplication.presentation.dashboard.DashboardViewModel
import com.ammad.myapplication.presentation.login.LoginViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::LoginViewModel)
    viewModelOf(::DashboardViewModel)
    viewModelOf(::AddBookViewModel)
}
