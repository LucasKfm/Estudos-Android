package com.app4funbr.estudosandroid.di

import com.app4funbr.estudosandroid.home.data.InMemoryExampleRepository
import com.app4funbr.estudosandroid.home.domain.ExampleRepository
import com.app4funbr.estudosandroid.home.domain.GetExamplesUseCase
import com.app4funbr.estudosandroid.home.presentation.HomeViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

/** Módulo Koin do app. Cada novo exemplo que precisar de dependências registra as suas aqui. */
val appModule = module {
    singleOf(::InMemoryExampleRepository) bind ExampleRepository::class
    singleOf(::GetExamplesUseCase)
    viewModelOf(::HomeViewModel)
}
