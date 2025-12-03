package com.university
package com.university.models

import scala.collection.mutable.ListBuffer
import scala.util.Random

class Teacher(name: String, age: Int, address: Address, var salary: Double)
  extends Human(name, age, address) {

  private val students: ListBuffer[Student] = ListBuffer.empty 
  private val courses: ListBuffer[Course] = ListBuffer.empty  

  def getStudentCount: Int = students.length
  def getStudents: List[Student] = students.toList
  def getCourses: List[Course] = courses.toList

  // Додавання курсу викладачем
  def addCourse(course: Course): Unit = {
    if (!courses.exists(_.title == course.title)) {
      courses += course
      println(s"$name додав курс: ${course.title}")
    }
  }

  // Видалення курсу
  def removeCourse(courseTitle: String): Boolean = {
    courses.find(_.title == courseTitle) match {
      case Some(course) =>
        courses -= course
        println(s"$name видалив курс: $courseTitle")
        true
      case None =>
        println(s"Курс $courseTitle не знайдено")
        false
    }
  }

  def calculateMonthlySalary(): Double = {
    val teacherCourses = getCourses
    var totalSalary = 0.0

    teacherCourses.foreach { course =>
      val studentCount = course.getEnrolledStudents.size
      val monthlyCourseRevenue = studentCount * (course.getPrice / course.getDuration)
      totalSalary += monthlyCourseRevenue
    }
    totalSalary
  }

  def receiveSalary(): Unit = {
    val monthlySalary = calculateMonthlySalary()
    if (monthlySalary > 0) {
      val salaryToken = Token(monthlySalary, "UT")
      wallet.deposit(salaryToken)
      salary = monthlySalary
    }
  }

  def displayTeacherInfo(): String = {
    s"${super.displayInfo()} " +
      s"Зарплата: ${"%.1f".format(salary)}, Курси: ${courses.length}, ${wallet.displayBalance()}"
  }

  override def toString: String = displayTeacherInfo()
}