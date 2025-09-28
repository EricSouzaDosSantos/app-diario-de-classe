package com.example.diario_de_classe.ui.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import com.example.diario_de_classe.R
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
@Preview(showSystemUi = true)
fun LoginScreen(
    loginViewModel: LoginViewModel = viewModel()
) {
    val loginUiState by loginViewModel.uiState.collectAsState()
    val mediumPadding = dimensionResource(R.dimen.padding_medium)
    Column (
        modifier = Modifier
            .statusBarsPadding()
            .verticalScroll(
                rememberScrollState())
            .safeDrawingPadding()
            .padding(mediumPadding),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Card (
            modifier = Modifier
                .padding(mediumPadding),
            elevation = CardDefaults.cardElevation(18.dp),
        ){
            LoginTextField(
                label = stringResource(R.string.label_username),
                value = loginUiState.login,
                onTextChange = { loginViewModel.updateLogin(it) },
                modifier = Modifier
                    .padding(mediumPadding)
                    .align(Alignment.CenterHorizontally)
            )
            LoginTextField(
                label = stringResource(R.string.label_password),
                value = loginUiState.password,
                onTextChange = { loginViewModel.updatePassword(it) },
                modifier = Modifier
                    .padding(mediumPadding)
                    .align(Alignment.CenterHorizontally)
            )
            ButtonSubmit(
                modifier = Modifier.align(Alignment.CenterHorizontally)
                    .padding(mediumPadding),
                onClick = {},
                text = stringResource(R.string.button_login),)
        }
    }
}

@Composable
fun LoginTextField(
    label: String,
    onTextChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    isSingleLine: Boolean = true,
    value: String = "",
    isError: Boolean = false,
    labelError: String = ""
) {

    Column (
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ){
        Text(
            text = label,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = value,
            label = {Text(label)},
//            labelError = Text(labelError) ,
            onValueChange = onTextChange,
            isError = isError,
            singleLine = isSingleLine,
            modifier = Modifier
                .padding(bottom = 8.dp)
        )
    }

}

@Composable
fun ButtonSubmit(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    text: String = "",
) {
    Button(
        onClick = onClick,
        modifier = modifier
    ) {
        Text(text = text)
    }
}
