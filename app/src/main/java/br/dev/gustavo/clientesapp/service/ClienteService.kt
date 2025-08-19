package br.dev.gustavo.clientesapp.service

import br.dev.gustavo.clientesapp.model.Cliente
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.HTTP
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Url

interface ClienteService {

    @POST("clientes")
    fun gravar(@Body cliente: Cliente):  Call<Cliente>

    @GET("clientes")
    fun exibirTodos(): Call<List<Cliente>>

    @PUT("clientes")
    fun atualizar(@Body cliente: Cliente): Call<Cliente>

    @HTTP(method = "DELETE", path = "clientes", hasBody = true)
    fun remover(@Body cliente: Cliente): Call<Unit>

    @GET("clientes/{id}")
    fun exibirPorId(@Path("id")id: Long): Call<Cliente>

}