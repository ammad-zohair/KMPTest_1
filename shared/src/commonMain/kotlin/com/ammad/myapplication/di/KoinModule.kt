package com.ammad.myapplication.di

import com.ammad.myapplication.data.local.db.getRoomDatabase
import com.ammad.myapplication.navigation.Navigator
import org.koin.core.KoinApplication
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.module

expect val targetModule : Module

val sharedModule = module {
    single {
        getRoomDatabase(get())
    }
//    single {
//        Navigator("Login")
//    }
}

fun initializeKoin(
    config: (KoinApplication.() -> Unit)? = null
) {
    startKoin {
        config?.invoke(this)
        modules(targetModule, sharedModule, navigationModule)
    }
}