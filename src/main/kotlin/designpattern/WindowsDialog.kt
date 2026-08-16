package org.example.designpattern

// Implementação concreta do diálogo para Windows.
class WindowsDialog : Dialog() {
    override fun createButton(): Button = WindowsButton()
}
