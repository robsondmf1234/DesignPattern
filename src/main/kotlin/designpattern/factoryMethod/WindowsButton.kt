package org.example.designpattern.factoryMethod

// Botão específico para o ambiente Windows.
class WindowsButton : Button {
    override fun render() = println("Renderizando botão do Windows")
}