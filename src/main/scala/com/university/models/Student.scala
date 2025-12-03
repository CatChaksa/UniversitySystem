package com.university
package com.university.models

import scala.collection.mutable.ListBuffer

class Student(name: String, age: Int, address: Address,
              val group: String, var scholarship: Double,
              var grade: Double)
  extends Human(name, age, address) {

  private var currentMonth: Int = 1

  def setCurrentMonth(month: Int): Unit = {
    currentMonth = month
  }

  private val purchasedCourses: ListBuffer[Course] = ListBuffer.empty

  def payForCourse(course: Course, month: Int): Boolean = {
    val monthlyFee = course.getPrice / course.getDuration

    if (wallet.balanceAmount < monthlyFee) {
      val missingAmount = monthlyFee - wallet.balanceAmount
      println(s" Студент $name купує ${"%.2f".format(missingAmount)} токенів на біржі")
      buyTokens(missingAmount)
    }

    if (wallet.balanceAmount >= monthlyFee) {
      wallet.withdraw(Token(monthlyFee, "UT"))
      println(s" Студент $name сплатив ${"%.2f".format(monthlyFee)} токенів за курс '${course.getTitle}'")
      true
    } else {
      println(s" Студент $name не має достатньо токенів для оплати курсу")
      false
    }
  }

  def getPurchasedCourses: List[Course] = purchasedCourses.toList

  def addToPurchasedCourses(course: Course): Unit = {
    if (!purchasedCourses.contains(course)) {
      purchasedCourses += course
    }
  }

  def getAllGrades(): Map[String, Int] = {
    purchasedCourses.flatMap { course =>
      val grades = (1 to 8).flatMap(month => course.getStudentGrades(this, month)).toList
      if (grades.nonEmpty) {
        val bestGrade = grades.max.toInt
        Some(course.title -> bestGrade)
      } else {
        None
      }
    }.toMap
  }

  def getAverageGrade(): Double = {
    val allGrades = purchasedCourses.flatMap { course =>
      (1 to 8).flatMap(month => course.getStudentGrades(this, month))
    }

    if (allGrades.nonEmpty) {
      val avg = allGrades.sum / allGrades.size
      grade = avg
      avg
    } else {
      0.0
    }
  }

  //Виводить інформацію
  def displayStudentInfo(): String = {
    val avgGrade = getAverageGrade()

    s"${super.displayInfo()}, Група: $group, " +
      s"Стипендія: $scholarship, " +
      s"Середній бал: ${f"$avgGrade%.1f"}, " +
      s"${wallet.displayBalance()}"
  }


  override def toString: String = displayStudentInfo()
}
