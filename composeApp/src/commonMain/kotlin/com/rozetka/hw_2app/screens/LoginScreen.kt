package com.rozetka.hw_2app.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rozetka.hw_2app.LoginUiEvent
import com.rozetka.hw_2app.LoginUiState
import com.rozetka.hw_2app.LoginViewModel


@Composable
fun LoginScreen(viewModel: LoginViewModel = viewModel(), onNavigateToMain: () -> Unit) {
    val state by viewModel.state.collectAsState()
    val scrollState = rememberScrollState()

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            if (event is LoginUiEvent.LoginSuccessEvent) {
                onNavigateToMain()
            }
        }
    }

    val loginFormContent = remember {
        movableContentOf { currentState: LoginUiState ->
            LoginFieldsAndButton(
                login = currentState.login,
                pass = currentState.pass,
                isButtonActive = currentState.isLoginButtonActive,
                isLoading = currentState.isLoading,
                error = currentState.error,
                onLoginChange = viewModel::onUsernameChanged,
                onPasswordChange = viewModel::onPasswordChanged,
                onLoginClick = viewModel::onLoginClicked
            )
        }
    }

    Surface(modifier = Modifier.fillMaxSize()) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val isLandscape = maxWidth > maxHeight

            AnimatedContent(
                targetState = isLandscape,
                transitionSpec = {
                    fadeIn(animationSpec = tween(400)) togetherWith fadeOut(animationSpec = tween(400))
                },
                label = "orientation_transition"
            ) { targetIsLandscape ->
                if (targetIsLandscape) {
                    Row(
                        modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        HeaderSection(modifier = Modifier.weight(1f))
                        Column(
                            modifier = Modifier.weight(1f).verticalScroll(scrollState),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            loginFormContent(state)
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier.fillMaxSize().verticalScroll(scrollState).padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        HeaderSection()
                        Spacer(Modifier.height(40.dp))
                        loginFormContent(state)
                    }
                }
            }
        }
    }
}

@Composable
private fun HeaderSection(modifier: Modifier = Modifier) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "Вход в Reddit",
            style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = "Продолжая, вы соглашаетесь с пользовательским соглашением.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun LoginFieldsAndButton(
    login: String,
    pass: String,
    isButtonActive: Boolean,
    isLoading: Boolean,
    error: String?,
    onLoginChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLoginClick: () -> Unit
) {
    OutlinedTextField(
        value = login,
        onValueChange = onLoginChange,
        label = { Text("Логин") },
        singleLine = true,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
    )

    OutlinedTextField(
        value = pass,
        onValueChange = onPasswordChange,
        label = { Text("Пароль") },
        singleLine = true,
        visualTransformation = PasswordVisualTransformation(),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
    )

    if (error != null) {
        Text(text = error, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(bottom = 8.dp))
    }

    Button(
        onClick = onLoginClick,
        enabled = isButtonActive && !isLoading,
        modifier = Modifier.fillMaxWidth().height(64.dp).padding(top = 16.dp),
        shape = RoundedCornerShape(20.dp)
    ) {
        if (isLoading) {
            CircularProgressIndicator(color = MaterialTheme.colorScheme.onPrimary, modifier = Modifier.size(24.dp))
        } else {
            Text("Войти", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
        }
    }
}