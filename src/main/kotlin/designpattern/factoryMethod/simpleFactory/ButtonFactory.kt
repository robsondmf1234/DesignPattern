package org.example.designpattern.factoryMethod.simpleFactory

class ButtonFactory {
    fun createButton(type: String): Button {
        return when (type) {
            "windows" -> WindowsButton()
            "mac" -> MacButton()
            else -> throw IllegalArgumentException("Tipo inválido: $type")
        }
    }
}