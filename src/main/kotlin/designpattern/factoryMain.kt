package org.example.designpattern

// Exemplo de uso do padrão Factory Method.
// O cliente trabalha com a abstração Dialog e não precisa conhecer a classe concreta.
fun main() {
    val dialog: Dialog = WindowsDialog()
    val dialog2 = MacDialog()

    dialog2.renderDialog()
    dialog.renderDialog()
}