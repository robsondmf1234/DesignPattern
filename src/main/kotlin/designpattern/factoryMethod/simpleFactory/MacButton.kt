package org.example.designpattern.factoryMethod.simpleFactory

// Implementação concreta do botão para o ambiente Mac.
class MacButton : Button {
    override fun render() = println("Renderizando botão do Mac")
}
