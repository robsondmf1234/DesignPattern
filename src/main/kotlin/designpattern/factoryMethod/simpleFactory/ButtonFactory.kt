package org.example.designpattern.factoryMethod.simpleFactory

// Fábrica simples responsável por encapsular a lógica de criação dos botões.
// A decisão de qual implementação instanciar fica centralizada aqui.
class ButtonFactory {
    fun createButton(type: String): Button {
        return when (type) {
            "windows" -> WindowsButton()
            "mac" -> MacButton()
            else -> throw IllegalArgumentException("Tipo inválido: $type")
        }
    }
}