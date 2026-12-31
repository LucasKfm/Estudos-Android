package com.app4funbr.estudosandroid.home.presentation

import androidx.lifecycle.ViewModel
import com.app4funbr.estudosandroid.home.domain.Example
import com.app4funbr.estudosandroid.home.domain.GetExamplesUseCase

/** Expõe a lista de exemplos para a tela inicial. */
class HomeViewModel(getExamples: GetExamplesUseCase) : ViewModel() {
    val examples: List<Example> = getExamples()
}
