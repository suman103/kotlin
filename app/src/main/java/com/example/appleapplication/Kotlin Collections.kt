package com.example.appleapplication

fun main() {
    // Call different examples one by one
    displayList()
    displaySet()
    displayMap()
    displayMutableMap()
}

// ---------- LIST ----------
fun displayList() {
    val numbers = listOf("one", "two", "three", "four")

    println("=== List Example ===")
    println("Number of elements: ${numbers.size}")
    println("Third element: ${numbers[2]}")
    println("Fourth element: ${numbers.get(3)}")
    println("Index of element \"two\": ${numbers.indexOf("two")}")
    println()
}

// ---------- SET ----------
fun displaySet() {
    val numbers = setOf(1, 2, 3, 4)
    val numbersBackwards = setOf(4, 3, 2, 1)

    println("=== Set Example ===")
    for (element in numbers) {
        println("Element: $element")
    }

    println("The sets are equal: ${numbers == numbersBackwards}")
    println()
}

// ---------- MAP ----------
fun displayMap() {
    val countriesCapitals = mapOf(
        "Nepal" to "Kathmandu",
        "China" to "Beijing",
        "India" to "New Delhi"
    )

    println("=== Map Example ===")
    println("All keys: ${countriesCapitals.keys}")
    println("All values: ${countriesCapitals.values}")
    println("Capital of Nepal is: ${countriesCapitals["Nepal"]}")
    println()
}

// ---------- MUTABLE MAP ----------
fun displayMutableMap() {
    val studentMarks = mutableMapOf(
        "ram" to 45,
        "shyam" to 55,
        "hari" to 65,
        "gita" to 75
    )

    // Modify existing and add new entries
    studentMarks["ram"] = 60
    studentMarks.put("sabin", 80)

    println("=== Mutable Map Example ===")
    print("Enter student name: ")
    val input = readln().lowercase()

    // Safe access to avoid null
    val mark = studentMarks[input]
    if (mark != null) {
        println("$input's mark: $mark")
    } else {
        println("Student not found!")
    }
    println()
}
