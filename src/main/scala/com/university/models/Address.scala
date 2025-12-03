package com.university
package com.university.models

case class Address(country: String, city: String) {
  def displayAddress(): String = s"$city, $country"
  override def toString: String = displayAddress()
}
