package org.example.designpattern.factoryMethod

// Classe base do padrão Factory Method.
// A lógica principal da interface é definida aqui,
// mas a criação do botão é delegada para as subclasses.
abstract class Dialog {
    fun renderDialog() {
        val button = createButton()
        button.render()
    }

    // Factory Method: cada subclasse decide qual tipo de botão será criado.
    abstract fun createButton(): Button
}