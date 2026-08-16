package org.example.designpattern.factoryMethod

// Botão específico para o ambiente Mac.
class MacButton : Button {
    override fun render() = println("Renderizando botão do Mac")
}