package br.dev.gustavo.clientesapp.teste

import br.dev.gustavo.clientesapp.model.Cliente
import br.dev.gustavo.clientesapp.service.RetrofitFactory

fun main() {

    val c1 = Cliente(
                    nome = "Cesar Cohen",
                    email = "cesarnight@email.com"
                    )

    val retrofit = RetrofitFactory().getClienteService()
    val cliente = retrofit.gravar(c1)

}