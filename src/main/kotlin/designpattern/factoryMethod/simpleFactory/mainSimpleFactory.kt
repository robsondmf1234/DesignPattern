package org.example.designpattern.factoryMethod.simpleFactory

// Exemplo de uso do padrão Simple Factory.
// O cliente solicita um botão por tipo e a fábrica decide qual classe instanciar.
fun main() {
    val factory = ButtonFactory()

    val button1 = factory.createButton("windows")
    val button2 = factory.createButton("mac")

    button1.render()
    button2.render()
}