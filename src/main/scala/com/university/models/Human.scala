package com.university
package com.university.models

import com.university.services.Trading

class Human(val name: String, val age: Int, val address: Address) extends Trading {
  val wallet: Wallet = new Wallet(this)

  // Повернення інформації
  def displayInfo(): String = {
    s"Ім'я: $name, Вік: $age, Адреса: ${address.displayAddress()}"
  }
  override def toString: String = displayInfo()

  // Купівля курсу
  override def buy(course: Course, token: Token): Boolean = {
    if (wallet.withdraw(Token(course.price, token.symbol))) {
      println(s"$name успішно придбав курс: ${course.title}")
      true
    } else {
      println(s"$name не зміг придбати курс: ${course.title}")
      false
    }
  }

  // Продаж курсу
  override def sell(course: Course, price: Double): Unit = {
    println(s"$name виставив на продаж курс: ${course.title} за $price токенів")
  }

  override def buyTokens(amount: Double): Boolean = {
    val tokens = Token(amount, "UT")
    wallet.deposit(tokens)
    true
  }
}