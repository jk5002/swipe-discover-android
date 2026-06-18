package com.swipediscover.app.model

data class Venue(
    val id: Int,
    val name: String,
    val tags: List<String>,
    val rating: Float,
    val price: String,
    val description: String,
    val category: VenueCategory = VenueCategory.RESTAURANT
)

enum class VenueCategory(val label: String) {
    RESTAURANT("Restaurants"),
    BAR("Bars"),
    CAFE("Cafes"),
    ACTIVITY("Activities")
}

val sampleVenues = listOf(
    Venue(
        id = 1,
        name = "The Witchery",
        tags = listOf("Fine Dining", "Scottish", "Gothic", "Historic"),
        rating = 4.0f,
        price = "£££",
        description = "A gothic fine dining experience in the shadow of Edinburgh Castle. Known for its theatrical ambiance and exceptional Scottish cuisine.",
        category = VenueCategory.RESTAURANT
    ),
    Venue(
        id = 2,
        name = "Cafe Royal",
        tags = listOf("Bar", "Scottish", "Victorian"),
        rating = 4.3f,
        price = "££",
        description = "An iconic Victorian bar and restaurant in the heart of Edinburgh, celebrated for its stunning tiled portraits and classic atmosphere.",
        category = VenueCategory.BAR
    ),
    Venue(
        id = 3,
        name = "The Dome",
        tags = listOf("Restaurant", "Cocktails", "Landmark"),
        rating = 4.2f,
        price = "£££",
        description = "A spectacular Edinburgh landmark housed in a former banking hall with a magnificent domed ceiling, serving modern European cuisine and cocktails.",
        category = VenueCategory.RESTAURANT
    ),
    Venue(
        id = 4,
        name = "Dishoom",
        tags = listOf("Indian", "Brunch", "Cocktails"),
        rating = 4.6f,
        price = "££",
        description = "Inspired by the Irani cafes of old Bombay, Dishoom serves outstanding Indian food in a buzzing, atmospheric setting. Famous for bacon naan rolls.",
        category = VenueCategory.RESTAURANT
    ),
    Venue(
        id = 5,
        name = "The Bon Vivant",
        tags = listOf("Bar", "Cocktails", "Whisky"),
        rating = 4.4f,
        price = "££",
        description = "An intimate whisky bar and kitchen in the New Town offering an impressive selection of Scottish whiskies and creative small plates.",
        category = VenueCategory.BAR
    ),
    Venue(
        id = 6,
        name = "Brew Lab Coffee",
        tags = listOf("Coffee", "Brunch", "Artisan"),
        rating = 4.5f,
        price = "£",
        description = "Edinburgh's premier specialty coffee destination, serving exceptional single-origin coffee and fresh pastries in a stylish industrial space.",
        category = VenueCategory.CAFE
    ),
    Venue(
        id = 7,
        name = "Arthur's Seat Hike",
        tags = listOf("Outdoor", "Historic", "Views"),
        rating = 4.8f,
        price = "£",
        description = "Climb the ancient volcano at the heart of Edinburgh for breathtaking panoramic views of the city and beyond. A must-do Fringe activity.",
        category = VenueCategory.ACTIVITY
    ),
    Venue(
        id = 8,
        name = "The Standing Order",
        tags = listOf("Pub", "Historic", "Real Ale"),
        rating = 4.1f,
        price = "£",
        description = "A grand Wetherspoons pub in a converted bank building on George Street, perfect for watching Fringe crowds pass by over a pint.",
        category = VenueCategory.BAR
    )
)
