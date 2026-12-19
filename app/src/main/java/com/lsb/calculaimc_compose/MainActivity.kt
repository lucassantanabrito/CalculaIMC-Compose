package com.lsb.calculaimc_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.lsb.calculaimc_compose.ui.theme.CalculaIMCComposeTheme
import com.lsb.calculaimc_compose.viewModel.ImcViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculaIMCComposeTheme {

                val navController: NavHostController = rememberNavController()

                NavHost(navController = navController, startDestination = "home") {
                    composable("home") {
                        CalculaIMCScreen(
                            onNavigateToDeveloper = {
                                navController.navigate("developer")
                            }
                        )
                    }

                    composable("developer") {
                        DeveloperScreen()
                    }
                }


//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    CalculaIMCScreen(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
            }
        }
    }
}

@Composable
fun CalculaIMCScreen(
    modifier: Modifier = Modifier,
    viewModel: ImcViewModel = viewModel(),
    onNavigateToDeveloper: () -> Unit
) {

    Column(
        modifier = modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        OutlinedTextField(
            value = viewModel.peso,
            onValueChange = {viewModel.onChangePeso(it)},
            label = {Text("Peso em Kg")},
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        OutlinedTextField(
            value = viewModel.altura,
            onValueChange = {viewModel.onChangeAltura(it)},
            label = {Text("Altura em m")},
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        if (viewModel.resultadoDouble > 0) {
            PanelResult(viewModel.resultado)
        }

        PanelButtons(
            onCalcularIMC = { viewModel.calcularIMC() },
            onLimparTela = { viewModel.limparTela() }
        )

        Button(
            onClick = onNavigateToDeveloper,
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Text("Sobre o desenvolvedor")
        }
    }

}

@Composable
fun PanelResult(
    resultado: String,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(MaterialTheme.colorScheme.primary),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Resultado:",
            modifier = Modifier.padding(8.dp)
        )

        Text(
            text = resultado,
            modifier = Modifier.padding(8.dp),
            style = MaterialTheme.typography.headlineLarge

        )
    }
}

@Composable
fun PanelButtons(
    onCalcularIMC: () -> Unit,
    onLimparTela: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row {
        Button(
            onClick = onCalcularIMC,
            modifier = Modifier
                .padding(8.dp)
                .weight(1f)
        ) {
            Text("Calcular")
        }

        Button(
            onClick = onLimparTela,
            Modifier
                .padding(8.dp)
                .weight(1f),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
        ) {
            Text("Limpar")
        }
    }
}

@Composable
fun DeveloperScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Desenvolvido por: ")
        Text(
            text = "lucassantanabrito@utfpr.edu.br",

        )
    }
}

@Preview(showBackground = true)
@Composable
fun DeveloperScreenPreview() {
    DeveloperScreen()
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CalculaIMCComposeTheme {
        CalculaIMCScreen(onNavigateToDeveloper = {})
    }
}