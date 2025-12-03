package com.university
package com.university.services

import scala.collection.mutable.ListBuffer
import com.university.models.Course
import com.university.models.Token

object UniversityMarketplace {
  private val availableCourses: ListBuffer[Course] = ListBuffer.empty
  private val baseToken = Token(1, "UT") // University Token

  def initializeMarketplace(): Unit = {
    availableCourses += Course("Основи програмування", 100, 6)
    availableCourses += Course("Вища математика", 150, 8)
    availableCourses += Course("Бази даних", 200, 6)
    availableCourses += Course("Алгоритми та структури даних", 250, 8)
    availableCourses += Course("Веб-розробка", 180, 6)

    println("Маркетплейс університету ініціалізовано!")
  }

  def getAvailableCourses: List[Course] = availableCourses.toList
}