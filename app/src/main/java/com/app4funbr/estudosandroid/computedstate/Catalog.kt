package com.app4funbr.estudosandroid.computedstate

/** Categorias dos produtos de exemplo. */
enum class Category(val label: String) { Fruit("Frutas"), Drink("Bebidas"), Bakery("Padaria") }

/** Produto de exemplo usado nas demos de catálogo. */
data class Product(val name: String, val category: Category)

/** Lista fixa de produtos, suficiente para filtrar e agrupar. */
val sampleProducts: List<Product> = listOf(
    Product("Maçã", Category.Fruit),
    Product("Banana", Category.Fruit),
    Product("Laranja", Category.Fruit),
    Product("Suco de laranja", Category.Drink),
    Product("Água com gás", Category.Drink),
    Product("Café", Category.Drink),
    Product("Pão francês", Category.Bakery),
    Product("Pão de queijo", Category.Bakery),
    Product("Bolo de laranja", Category.Bakery),
)

/** Filtra [products] pelo nome e agrupa por categoria. Trabalho que aloca coleções novas. */
fun groupMatching(products: List<Product>, query: String): Map<Category, List<Product>> =
    products
        .filter { it.name.contains(query, ignoreCase = true) }
        .groupBy { it.category }
