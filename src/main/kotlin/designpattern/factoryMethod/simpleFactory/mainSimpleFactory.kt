package org.example.designpattern.factoryMethod.simpleFactory


fun main() {
    val factory = ButtonFactory()

    val button1 = factory.createButton("windows")
    val button2 = factory.createButton("mac")

    button1.render()
    button2.render()
}