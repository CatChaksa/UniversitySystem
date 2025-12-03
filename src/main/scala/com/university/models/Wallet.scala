package com.university
package com.university.models

class Wallet(owner: Human) {
  private var balance: Token = Token(0, "UT")

  // Поповнення гаманця
  def deposit(amount: Token): Unit = {
    (balance + amount) match {
      case Some(newBalance) =>
        balance = newBalance
        //println(s"${owner.name} отримав ${amount.amount} токенів")
      case None =>
        println(s"Помилка: не можна додати токени ${amount.symbol} до ${balance.symbol}")
    }
  }

  // Знаття токенів
  def withdraw(amount: Token): Boolean = {
    (balance - amount) match {
      case Some(newBalance) =>
        balance = newBalance
        true
      case None =>
        println(s"Помилка: недостатньо коштів або різні типи токенів")
        false
    }
  }

  def getBalance: Token = balance
  def balanceAmount: Double = balance.amount
  def displayBalance(): String = f"Баланс: ${balance.amount}%.1f UT"
}