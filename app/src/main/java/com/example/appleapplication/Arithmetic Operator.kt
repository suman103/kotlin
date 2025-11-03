package com.example.appleapplication

fun main() {
    var num1: Double = 10.6
    var num2: Double = 5.0
    var result: Double = 0.0

    result = num1 + num2
    println("num1 + num2 is $result")
    result = num1 - num2
    println("num1 - num2 is $result")
    result = num1 * num2
    println("num1 * num2 is $result")
    result = num1 / num2
    println("num1 / num2 is $result")
    result = num1 % num2
    println("num1 % num2 is $result")

    var x: Int = 20
    var y: Int = 10
    var z: Int = 0

    z = x + y
    println("z = x + y = $z")
    z += x
    println("z += x = $z")
    z -= x
    println("z -= x = $z")
    z *= x
    println("z *= x = $z")
    z /= x
    println("z /= x = $z")
    z %= x
    println("z %= x = $z")

    var number: Double = 7.6
    var isCheck: Boolean = true
    println("+number = ${+number}")
    println("-number = ${-number}")
    println("++number = ${++number}")
    println("--number = ${--number}")
    println("!isCheck = ${!isCheck}")
    println("---")
    var result2: Double = 4.7
    println("result2 : $result2")
    println("result2++ : " + result2++)

    var a: Int = 5
    var b: Int = 5

    println("a == b : " + (a == b))
    println("a != b : " + (a != b))
    println("a < b : " + (a < b))
    println("a > b : " + (a > b))
    println("a >= b : " + (a >= b))
    println("a <= b : " + (a <= b))

    var result3: Int = 5 + 2 * 4
    println("Result = " + result3)
    result3 = (5 + 2) * 4
    println("Result = " + result3)
    var x2: Int = 8
    var y2: Int = 4
    var z2: Int = 2
    var sum: Int = 0
    sum = x2 + --y2 + --z2
    print("x2 + --y2 + --z2 ::: $sum")

    // rangeTo() Function and "in" operator
    var myCharRange = 'a'.rangeTo('j')
    var testCharRange = 'a'..'j'

    var check = 'Z' in testCharRange
    println("mycharRange has Z : $check")
    println(myCharRange)
    println(testCharRange)

    // console Input in Android App Development
    print("Enter name: ")
    var name: String? = readLine()
    // The data user inputs is always a String so,
    // type conversion for data type other than String
    print("Enter age: ")
    var age: Int = readLine()!!.toInt()
}
