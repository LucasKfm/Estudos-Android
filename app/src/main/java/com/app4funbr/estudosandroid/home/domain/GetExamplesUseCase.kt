package com.app4funbr.estudosandroid.home.domain

/** Retorna os exemplos que aparecem na tela inicial. */
class GetExamplesUseCase(private val repository: ExampleRepository) {
    operator fun invoke(): List<Example> = repository.getExamples()
}
