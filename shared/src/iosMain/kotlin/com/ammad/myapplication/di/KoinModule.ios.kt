package com.ammad.myapplication.di

import com.ammad.myapplication.db.getDatabaseBuilder
import org.koin.dsl.module

actual val targetModule = module {
    single { getDatabaseBuilder() }
}
