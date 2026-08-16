package org.example.designpattern.factoryMethod.simpleFactory

// Contrato comum para todos os tipos de botões do exemplo Simple Factory.
// Qualquer implementação deve saber como se renderizar na interface.
interface Button {
    fun render()
}