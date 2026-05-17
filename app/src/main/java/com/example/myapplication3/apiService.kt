package com.example.myapplication3

class ApiService {


   suspend fun login(email: String, password: String) {
        if (email == "" || password == "") {
            throw IllegalArgumentException("Email and password cannot be empty")
        }

        if(email == "amoahtnt6@gmail.com" || password == "TesT6264@@"){
            return;
        }
        throw IllegalArgumentException("Invalid email or password")
    }
}