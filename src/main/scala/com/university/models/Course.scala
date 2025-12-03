package com.university
package com.university.models

import scala.collection.mutable.ListBuffer
import scala.util.Random
import com.university.services.GradingSystem

case class Course(title: String, price: Double, duration: Int) {
  private val enrolledStudents: ListBuffer[Student] = ListBuffer.empty
  private val studentGrades: scala.collection.mutable.Map[String, List[(Int, Double)]] = scala.collection.mutable.Map()
  private var teacher: Option[Teacher] = None

  // Запис студента на курс
  def enrollStudent(student: Student): Boolean = {
    if (!enrolledStudents.contains(student)) {
      enrolledStudents += student
      true
    } else {
      false
    }
  }

  // Додавання оцінки студенту за конкретний місяць
  def addGrade(student: Student, grade: Double, month: Int): Boolean = {
    if (enrolledStudents.contains(student) && grade >= 0 && grade <= 5) {
      val grades = studentGrades.getOrElse(student.name, List.empty)
      studentGrades(student.name) = grades :+ (month, grade)
      true
    } else {
      false
    }
  }

  // Отримання оцінок студента за конкретний місяць
  def getStudentGrades(student: Student, month: Int): List[Double] = {
    studentGrades.getOrElse(student.name, List.empty)
      .filter(_._1 == month)
      .map(_._2)
  }

  // Отримання всіх оцінок студента
  def getStudentAllGrades(student: Student): List[(Int, Double)] = {
    studentGrades.getOrElse(student.name, List.empty)
  }

  // Розподіл винагород за оцінки
  def distributeRewards(month: Int): Unit = {
    enrolledStudents.foreach { student =>
      val monthlyGrades = getStudentGrades(student, month)
      if (monthlyGrades.nonEmpty) {
        val lastGrade = monthlyGrades.last // остання оцінка за місяць
        val monthlyPrice = price / duration // ціна за один місяць
        val rewardAmount = GradingSystem.calculateReward(lastGrade, monthlyPrice)
        if (rewardAmount > 0) {
          val rewardToken = Token(rewardAmount, "UT")
        }
      }
    }
  }

  // Призначення викладача курсу
  def assignTeacher(teacher: Teacher): Unit = {
    this.teacher = Some(teacher)
  }

  def getEnrolledStudents: List[Student] = enrolledStudents.toList
  def getStudentCount: Int = enrolledStudents.length
  def getTeacher: Option[Teacher] = teacher
  def getTitle: String = title
  def getPrice: Double = price
  def getDuration: Int = duration

  override def toString: String = s"$title - $price токенів ($duration місяців)"
}
