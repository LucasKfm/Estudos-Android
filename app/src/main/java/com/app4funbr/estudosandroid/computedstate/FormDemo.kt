package com.app4funbr.estudosandroid.computedstate

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.computedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.app4funbr.estudosandroid.core.ui.theme.EstudosTheme

private const val MIN_PASSWORD_LENGTH = 10

/**
 * Exemplo 2 do artigo: habilitar o botão quando o formulário é válido.
 *
 * São duas checagens baratas de String, sem alocação nem iteração: `computedStateOf` é suficiente.
 */
@Composable
fun FormDemo(modifier: Modifier = Modifier) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }

    val canSubmit by remember {
        computedStateOf { email.isNotBlank() && password.length >= MIN_PASSWORD_LENGTH }
    }
    val recompositions = rememberRecompositionCount()

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        RecompositionCounter(recompositions)
        FormField("Email", email) { email = it }
        FormField("Senha (mínimo $MIN_PASSWORD_LENGTH caracteres)", password) { password = it }
        SubmitButton(enabled = canSubmit)
    }
}

@Composable
private fun FormField(label: String, value: String, onChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
    )
}

@Composable
private fun SubmitButton(enabled: Boolean) {
    Button(onClick = {}, enabled = enabled, modifier = Modifier.fillMaxWidth()) {
        Text("Criar conta")
    }
}

@Preview(showBackground = true)
@Composable
private fun FormDemoPreview() {
    EstudosTheme { FormDemo() }
}
