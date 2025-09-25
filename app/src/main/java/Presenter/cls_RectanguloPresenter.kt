package com.example.RectanguloMVP.Presenter

import com.example.RectanguloMVP.Contract.Rectangulocontract
import com.example.RectanguloMVP.Model.Cls_RectanguloModel

class cls_RectanguloPresenter(private val vista: Rectangulocontract.RectanguloVista): Rectangulocontract.RectanguloPresenter {
    private val modelo: Rectangulocontract.RectanguloModel= Cls_RectanguloModel()

    override fun CalculaArea(lado1: Float, lado2: Float) {
        if(modelo.VerificarRectangulo(lado1,lado2)){
            val area=modelo.CalcularArea(lado1,lado2)
            vista.ShowArea(area)
        }else{
            vista.ShowError()
        }
    }

    override fun CalculaPerimetro(lado1: Float, lado2: Float) {
        if(modelo.VerificarRectangulo(lado1,lado2)){
            val p=modelo.CalcualrPerimetro(lado1,lado2)
            vista.ShowPerimetro(p)
        }else{
            vista.ShowError()
        }
    }

    override fun CalcularTipoRectangulo(
        lado1: Float,
        lado2: Float
    ) {
        TODO("Not yet implemented")
        if(modelo.VerificarRectangulo(lado1,lado2))
        {
            val t=modelo.CalcularTipoRectangulo(lado1,lado2)
            vista.ShowTipo(t)
        }
        else
        {
            vista.ShowError()
        }
    }
}