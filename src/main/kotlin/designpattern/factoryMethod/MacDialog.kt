package org.example.designpattern.factoryMethod

// Implementação concreta do diálogo para Mac.
class MacDialog : Dialog() {
    override fun createButton(): Button = MacButton()
}