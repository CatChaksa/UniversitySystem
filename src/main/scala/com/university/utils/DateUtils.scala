package com.university
package com.university.utils

import java.time.LocalDate

object DateUtils {
  // Поточний навчальний рік
  def getCurrentAcademicYear(): String = {
    val today = LocalDate.now()
    val year = if (today.getMonthValue >= 9) today.getYear else today.getYear - 1
    s"$year-${year + 1}"
  }

  // Визначення поточного семестру
  def getSemester(): String = {
    val month = LocalDate.now().getMonthValue
    if (month >= 9 || month <= 1) "1 семестр"
    else if (month >= 2 && month <= 6) "2 семестр"
    else "Літні канікули"
  }

  def getAcademicMonths(): List[String] = {
    if (getSemester() == "1 семестр") {
      List("Вересень", "Жовтень", "Листопад", "Грудень")
    } else {
      List("Січень", "Лютий", "Березень", "Квітень", "Травень")
    }
  }

  // Місяць за номером
  def getMonthName(monthNumber: Int): String = {
    val months = Map(
      1 -> "Вересень", 2 -> "Жовтень", 3 -> "Листопад", 4 -> "Грудень",
      5 -> "Січень", 6 -> "Лютий", 7 -> "Березень", 8 -> "Квітень",
      9 -> "Травень", 10 -> "Червень"
    )
    months.getOrElse(monthNumber, "Невідомий місяць")
  }
}
