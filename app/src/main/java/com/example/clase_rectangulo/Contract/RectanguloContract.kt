package com.example.clase_rectangulo.Contract

interface RectanguloContract {
    interface RectanguloView{
        fun ShowArea(area:Float);
        fun ShowPerimetro(perimetro:Float);
        fun ShowError();
    }
    interface RectanguloModel{
        fun CalcularArea(base: Float, altura: Float): Float
        fun CalcularPerimetro(base: Float, altura: Float): Float
        fun ValidarRectangulo(base: Float, altura: Float): Boolean
    }
    interface RectanguloPresenter{
        fun CalcularArea(base: Float, altura: Float)
        fun CalcularPerimetro(base: Float, altura: Float)
    }
}