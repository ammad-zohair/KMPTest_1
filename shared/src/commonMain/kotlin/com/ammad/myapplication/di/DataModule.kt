package com.ammad.myapplication.di

import com.ammad.myapplication.data.local.dao.BookDao
import com.ammad.myapplication.data.local.db.BookDatabase
import com.ammad.myapplication.data.local.db.getRoomDatabase
import com.ammad.myapplication.data.repository.AuthenticatorRepositoryImpl
import com.ammad.myapplication.data.repository.BookRepositoryImpl
import com.ammad.myapplication.domain.repository.AuthenticatorRepository
import com.ammad.myapplication.domain.repository.BookRepository
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val dataModule = module {
    single { getRoomDatabase(get()) }
    single<BookDao> { get<BookDatabase>().bookDao() }
    
    single<AuthenticatorRepository> { AuthenticatorRepositoryImpl() }
    single<BookRepository> { BookRepositoryImpl(dao = get()) }
}
