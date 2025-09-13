package com.app.atry.model

data class Product(
    var name: String,
    var quantity: String,
    var date: String,
    val stock: String,
    var index: Int
)

data class NewProduct(
    val name: String,
    val quantity: String,
    val date: String,
    val stock: String
)