package com.example.myapplication.network

import com.example.myapplication.model.Expense
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ExpenseApiService {
    @GET("expenses")
    suspend fun getExpenses(): List<Expense>

    @GET("expenses/{id}")
    suspend fun getExpenseById(@Path("id") id: String): Expense

    @POST("expenses")
    suspend fun addExpense(@Body expense: Expense): Expense

    @PUT("expenses/{id}")
    suspend fun updateExpense(
        @Path("id") id: String,
        @Body expense: Expense,
    ): Expense

    @DELETE("expenses/{id}")
    suspend fun deleteExpense(@Path("id") id: String): Response<Unit>
}
