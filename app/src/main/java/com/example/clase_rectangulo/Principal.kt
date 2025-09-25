package com.example.clase_rectangulo

import com.example.clase_rectangulo.Presenter.RectanguloPresenter
import com.example.clase_rectangulo.View.RectanguloView

fun main(){
    val vista = RectanguloView()
    val rectangulo = RectanguloPresenter(vista)
    vista.setPresenter(rectangulo)
    println("Punto de entrada...")
    vista.inicio()
}