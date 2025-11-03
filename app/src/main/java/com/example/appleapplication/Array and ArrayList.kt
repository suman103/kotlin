package com.example.appleapplication

fun main() {
    println("hello world")

    // multiple variable can be reassigned
    var age = 20
    age = 25
    println("Age")

    // immutable variable (cannot be reassigned)
    val roll = 15
    // roll = 10 // will cause an error
    println("Roll")

    // different data types
    var a: Boolean = true
    var b: Char = 'R'
    var c: Byte = 12
    var d: Short = -356
    var e: Int = 43543
    var f: Long = -51321354L
    var i: Float = 5.6451344F
    var h: Double = 7.32644564

    println(a)
    println(b)
    println(c)
    println(d)
    println(e)
    println(f)
    println(i)
    println(h)
}
