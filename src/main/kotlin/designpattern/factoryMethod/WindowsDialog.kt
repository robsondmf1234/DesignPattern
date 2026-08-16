package org.example.designpattern.factoryMethod

// Implementação concreta do diálogo para Windows.
class WindowsDialog : Dialog() {
    override fun createButton(): Button = WindowsButton()
}