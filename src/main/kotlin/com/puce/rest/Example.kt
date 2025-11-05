package com.puce.rest

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class Example {

    val square: Square = Square().apply {
        sidesNumber = 4
        anotherthing
    }
    val triangle: Triangle = Triangle().apply { sidesNumber = 4 }

    @GetMapping("/hello")
    fun hello(): String {
        return "Hola Mundo"
    }

    @GetMapping("/square")
    fun square(): GeometricForm {
        return square
    }
}

open class GeometricForm {
    var sidesNumber: Int = 0
}

class Square: GeometricForm() {
    var anotherthing: Int = 1
}

class Triangle: GeometricForm() {}

