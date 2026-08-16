package org.example.designpattern.factoryMethod

// Contrato comum para todos os tipos de botões.
// Qualquer botão que entrar no sistema deve saber como se renderizar.
interface Button {
    fun render()
}