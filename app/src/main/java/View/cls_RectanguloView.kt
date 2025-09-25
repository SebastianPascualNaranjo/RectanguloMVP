package com.example.RectanguloMVP.View
import com.example.RectanguloMVP.Contract.Rectangulocontract
class cls_RectanguloView: Rectangulocontract.RectanguloVista {
    private lateinit var presenter: Rectangulocontract.RectanguloPresenter
    fun setPresenter(presentador: Rectangulocontract.RectanguloPresenter) {
        presenter = presentador
    }
    fun inicio() {
        println("--- Menu de opciones...")
        println("[1]    Calcular el Area...")
        println("[2]    Calcular el Perimetro...")
        println("[3]    Calcular el Tipo...")
        println("Elije una opcion...")
        val op = readln().toString()


        println("--- Calculadora de Rectangulos ---")
        println("Captura la base del rectangulo")
        val l1 = readln().toFloat()
        println("Captura la altura del rectangulo")
        val l2 = readln().toFloat()



        when (op) {
            "1" -> presenter.CalculaArea(l1, l2)
            "2" -> presenter.CalculaPerimetro(l1, l2)
            "3" -> presenter.CalcularTipoRectangulo(l1, l2)
        }
    }

    override fun ShowArea(Area: Float) {
        println("El area del triangulo es : ${Area} m2")
        TODO("Not yet implemented")
    }

    override fun ShowPerimetro(Perimetro: Float) {
        println("El perimetro del Triangulo es : ${Perimetro}")

        TODO("Not yet implemented")
    }

    override fun ShowTipo(Tipo: String) {
        println("El Rectangulo Capturado es : ${Tipo}")
        TODO("Not yet implemented")
    }

    override fun ShowError() {
        println("El Rectangulo Capturado no es posible segun sus lados")
        TODO("Not yet implemented")
    }
}