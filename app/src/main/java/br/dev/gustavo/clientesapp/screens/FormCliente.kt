package br.dev.gustavo.clientesapp.screens

import android.util.Patterns
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import br.dev.gustavo.clientesapp.model.Cliente
import br.dev.gustavo.clientesapp.service.RetrofitFactory
import br.dev.gustavo.clientesapp.ui.theme.ClientesAppTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import retrofit2.await

@Composable
fun FormCliente(navController: NavHostController?) {

    // variáveis de estado para utilizar no outlined
    var nomeCliente by remember {
        mutableStateOf("")
    }
    var emailCliente by remember {
        mutableStateOf("")
    }

    //variáveis de estado para validar a entrada do cliente
    var isNomeError by remember { mutableStateOf(false) }
    var isEmailError by remember { mutableStateOf(false) }

    fun validar(): Boolean{
        isNomeError = nomeCliente.length < 1
        isEmailError =  !Patterns.EMAIL_ADDRESS.matcher(emailCliente).matches()
        return !isNomeError && !isEmailError
    }

    var mostrarTelaSucesso by remember {
        mutableStateOf(false)
    }

    //cria uma instancia do retrofit factory
    val clientesApi = RetrofitFactory().getClienteService()

    Column (
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize()
    ) {
        Row {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Icone do cadastro"
            )
            Text(
                text = "Novo Clinte",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer( modifier = Modifier.height(32.dp))
        OutlinedTextField(
            value = nomeCliente,
            onValueChange = { nome ->
                nomeCliente = nome
            },
            label = {
                Text(text = "Nome do Cliente")
            },
            supportingText = {
                if (isNomeError) {
                    Text(text = "Nome do cliente é obrigatório")
                }
            },
            isError = isNomeError,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = emailCliente,
            onValueChange = { email ->
                emailCliente = email
            },
            label = {
                Text(text = "E-mail do Cliente")
            },
            supportingText = {
                if (isEmailError) {
                    Text(text = "O email do cliente é obrigatorio")
                }
            },
            isError = isEmailError,
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                //Criar um cliente com os dados informados
                if (validar()) {
                    val cliente = Cliente(
                        nome = nomeCliente,
                        email = emailCliente
                    )
                    // Requisição post para a API
                    GlobalScope.launch(Dispatchers.IO) {
                        val novoCliente = clientesApi.gravar(cliente).await()
                        mostrarTelaSucesso = true
                    }
                }else{
                    println("*******************Os dados são inválidos****************************")
                }
            },
            modifier = Modifier
                .padding(top = 32.dp)
                .fillMaxWidth()
        ) {
            Text(text = "Criar Cliente")
        }
        if (mostrarTelaSucesso){
            AlertDialog(
                onDismissRequest = {},
                title = { Text(text = "Sucesso!") },
                text = { Text(text = "Cliente Gravado Com Sucesso!") },
                confirmButton = {
                    Button(
                        onClick = {
                            navController!!.navigate("Home")
                        }
                    ) {
                        Text(text = "OK")
                    }
                }
            )
        }
    }
}

@Preview (showBackground = true)
@Composable
private fun FormClientePreview() {
    ClientesAppTheme {
        FormCliente(null)
    }
}