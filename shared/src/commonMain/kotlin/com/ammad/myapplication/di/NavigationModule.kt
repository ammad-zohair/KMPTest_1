package com.ammad.myapplication.di

import com.ammad.myapplication.navigation.Navigator
import org.koin.dsl.module

val navigationModule = module {
    single { Navigator() }
}
