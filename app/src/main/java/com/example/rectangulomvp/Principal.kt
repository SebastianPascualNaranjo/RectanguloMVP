package com.example.rectangulomvp

import com.example.RectanguloMVP.Contract.Rectangulocontract
import com.example.RectanguloMVP.Presenter.cls_RectanguloPresenter
import com.example.RectanguloMVP.View.cls_RectanguloView

fun main(){
    println("Calculadora de Rectangulos")
    val vista= cls_RectanguloView()
    val presenter= cls_RectanguloPresenter(vista)
    vista.setPresenter(presenter)
    vista.inicio()
}