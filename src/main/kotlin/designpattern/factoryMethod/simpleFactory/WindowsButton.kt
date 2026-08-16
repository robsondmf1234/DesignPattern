package org.example.designpattern.factoryMethod.simpleFactory

// Implementação concreta do botão para o ambiente Windows.
class WindowsButton : Button {
    override fun render() = println("Renderizando botão do Windows")
}