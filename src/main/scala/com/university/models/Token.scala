package com.university
package com.university.models

case class Token(amount: Double, symbol: String) {

  def +(other: Token): Option[Token] = {
    if (this.symbol == other.symbol)
      Some(Token(this.amount + other.amount, this.symbol))
    else
      None  
  }

  def -(other: Token): Option[Token] = {
    if (this.symbol == other.symbol && this.amount >= other.amount)
      Some(Token(this.amount - other.amount, this.symbol))
    else
      None  
  }

  def displayInfo(): String = s"$amount $symbol"
  override def toString: String = displayInfo()
}
