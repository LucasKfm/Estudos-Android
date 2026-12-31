package com.app4funbr.estudosandroid.home

import com.app4funbr.estudosandroid.home.data.InMemoryExampleRepository
import com.app4funbr.estudosandroid.home.domain.GetExamplesUseCase
import org.junit.Assert.assertTrue
import org.junit.Test

class GetExamplesUseCaseTest {
    @Test
    fun `retorna o exemplo computedStateOf registrado`() {
        val examples = GetExamplesUseCase(InMemoryExampleRepository())()

        assertTrue(examples.any { it.id == InMemoryExampleRepository.EXAMPLE_COMPUTED_STATE_OF })
    }
}
