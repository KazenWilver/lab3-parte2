package com.example.lab3_parte2.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab3_parte2.ui.components.BackTopAppBar
import com.example.lab3_parte2.ui.theme.Lab3Parte2Theme

private val availableLanguages = listOf("Português", "English", "Français")

/** Exercício 2: três definições (tema, notificações e idioma) e um botão que simula guardar. */
@Composable
fun SettingsScreen(
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit
) {
    val context = LocalContext.current
    var isDarkThemeEnabled by rememberSaveable { mutableStateOf(false) }
    var areNotificationsEnabled by rememberSaveable { mutableStateOf(true) }
    var selectedLanguage by rememberSaveable { mutableStateOf(availableLanguages.first()) }

    fun saveSettings() {
        Toast.makeText(context, "Definições guardadas", Toast.LENGTH_SHORT).show()
        onSaveClick()
    }

    Scaffold(
        topBar = { BackTopAppBar(title = "Definições", onBackClick = onBackClick) },
        bottomBar = {
            Button(
                onClick = ::saveSettings,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text("Guardar definições")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SettingSwitch(
                label = "Tema escuro",
                isChecked = isDarkThemeEnabled,
                onCheckedChange = { isDarkThemeEnabled = it }
            )
            SettingSwitch(
                label = "Notificações",
                isChecked = areNotificationsEnabled,
                onCheckedChange = { areNotificationsEnabled = it }
            )

            HorizontalDivider()

            Text(text = "Idioma", style = MaterialTheme.typography.titleMedium)
            availableLanguages.forEach { language ->
                LanguageOption(
                    language = language,
                    isSelected = language == selectedLanguage,
                    onSelect = { selectedLanguage = language }
                )
            }
        }
    }
}

@Composable
private fun SettingSwitch(
    label: String,
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyLarge)
        Switch(checked = isChecked, onCheckedChange = onCheckedChange)
    }
}

/** Linha inteira clicável com um botão de opção (radio button). */
@Composable
private fun LanguageOption(
    language: String,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .selectable(selected = isSelected, onClick = onSelect, role = Role.RadioButton),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = isSelected, onClick = null)
        Text(text = language, modifier = Modifier.padding(start = 8.dp))
    }
}

@Preview(showBackground = true)
@Composable
private fun SettingsScreenPreview() {
    Lab3Parte2Theme {
        SettingsScreen(onBackClick = {}, onSaveClick = {})
    }
}
