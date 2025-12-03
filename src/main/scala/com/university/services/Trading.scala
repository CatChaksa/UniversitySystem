package com.university
package com.university.services

import com.university.models.Course
import com.university.models.Token

trait Trading {
  def buy(item: Course, token: Token): Boolean
  def sell(course: Course, price: Double): Unit

  def buyTokens(amount: Double): Boolean
}
