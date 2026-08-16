package org.example.designpattern.factoryMethod

class MacDialog: Dialog() {
    override fun createButton(): Button = MacButton()
}