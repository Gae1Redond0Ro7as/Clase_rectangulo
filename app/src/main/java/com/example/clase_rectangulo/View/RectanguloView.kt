package com.example.clase_rectangulo.View

import com.example.clase_rectangulo.Contract.RectanguloContract

class RectanguloView: RectanguloContract.RectanguloView {
    private lateinit var presentador: RectanguloContract.RectanguloPresenter

    fun setPresenter(rectangulo: RectanguloContract.RectanguloPresenter) {
        presentador = rectangulo
    }

    fun inicio() {
        println(" Calculadora de Rectangulos ")
        println("Indique la base del rectangulo: ")
        val base = readln().toFloat()
        println("Indique la altura del rectangulo: ")
        val altura = readln().toFloat()

        println(" Menu de opciones ")
        println("(1) Calcular Area")
        println("(2) Calcular Perimetro")
        println("(3) Salir")
        val op: String = readln()

        when (op) {
            "1" -> presentador.CalcularArea(base, altura)
            "2" -> presentador.CalcularPerimetro(base, altura)
            "3" -> return
        }
    }

    override fun ShowArea(area: Float) {
        println("El area del rectangulo es: ${area} m2")
    }

    override fun ShowPerimetro(perimetro: Float) {
        println("El perimetro del rectangulo es: ${perimetro} m")
    }

    override fun ShowError() {
        println("La base y la altura no forman un rectángulo válido :(")
    }
}