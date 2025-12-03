package com.university
package com.university.services

import com.university.services._
import com.university.models._
import scala.util.Random
import scala.collection.mutable.ListBuffer

object UniversityPlatform {

  private val marketplace = UniversityMarketplace
  private var currentMonth: Int = 1

  def initialize(): Unit = {
    println("Ініціалізація університетської платформи...")
    marketplace.initializeMarketplace()
    println("Платформа готова до роботи!")
  }

  def showAvailableCourses(): Unit = {
    println("\n=== ДОСТУПНІ КУРСИ ===")
    marketplace.getAvailableCourses.foreach { course =>
      println(s" ${course.getTitle} - ${course.getPrice} токенів - ${course.getDuration} місяців")
    }
  }

  def getAvailableCourses: List[Course] = marketplace.getAvailableCourses

  // Запис на курси
  def enrollStudentInCourse(student: Student, course: Course): Boolean = {
    if (course.enrollStudent(student)) {
      student.addToPurchasedCourses(course)
      println(s" Студента ${student.name} записано на курс '${course.getTitle}'")
      true
    } else {
      println(s" Студент ${student.name} вже записаний на курс '${course.getTitle}'")
      false
    }
  }

  // МЕТОДИ ДЛЯ ЗВІТНОСТІ
  def getMonthlyDetailedReport(): Unit = {
    println(s"\n=== ДЕТАЛЬНИЙ ЗВІТ ЗА МІСЯЦЬ $currentMonth ===")

    val allCourses = marketplace.getAvailableCourses

    allCourses.foreach { course =>
      val enrolledStudents = course.getEnrolledStudents
      if (enrolledStudents.nonEmpty) {
        val monthlyPrice = course.getPrice / course.getDuration

        println(f"\nКурс: ${course.getTitle} (${monthlyPrice}%.2f токенів/місяць)")
        println(s"    Викладач: ${course.getTeacher.map(_.name).getOrElse("Не призначено")}")
        println(s"    Студентів: ${enrolledStudents.size}")

        enrolledStudents.foreach { student =>
          val grade = Random.between(1, 6).toDouble
          course.addGrade(student, grade, currentMonth)
          val grades = course.getStudentGrades(student, currentMonth)
          val gradeInfo = if (grades.nonEmpty) grades.map(_.toInt).mkString(", ") else "немає оцінок"

          val monthlyPrice = course.getPrice / course.getDuration
          val rewardAmount = if (grades.nonEmpty) {
            GradingSystem.calculateReward(grades.last, monthlyPrice)
          } else 0.0

          println(s"   ${student.name}: оцінки [$gradeInfo], винагорода ${"%.2f".format(rewardAmount)} токенів")
        }
      }
    }

    // Статистика тільки по курсах
    val totalStudentsInCourses = allCourses.flatMap(_.getEnrolledStudents).distinct.size
    val activeCourses = allCourses.count(_.getEnrolledStudents.nonEmpty)

    println(s"\nСТАТИСТИКА ПО КУРСАХ:")
    println(s"   Студентів на курсах: $totalStudentsInCourses")
    println(s"   Активних курсів: $activeCourses")
  }

  def getUniversityStatistics(students: List[Student], teachers: List[Teacher]): Map[String, Any] = {
    val allCourses = marketplace.getAvailableCourses
    val totalStudents = students.size
    val totalTeachers = teachers.size
    val totalCourses = allCourses.size
    val activeCourses = allCourses.count(_.getEnrolledStudents.nonEmpty)

    Map(
      "total_teachers" -> totalTeachers,
      "total_students" -> totalStudents,
      "total_courses" -> totalCourses,
      "active_courses" -> activeCourses,
      "current_month" -> currentMonth
    )
  }

  def processMonthlyPayments(): Unit = {
    println(s"\n ОПЛАТА ЗА МІСЯЦЬ $currentMonth")

    marketplace.getAvailableCourses.foreach { course =>
      course.getEnrolledStudents.foreach { student =>
        student.payForCourse(course, currentMonth)
      }
    }
  }

  def advanceToNextMonth(): Unit = {

    marketplace.getAvailableCourses.foreach { course =>
      course.distributeRewards(currentMonth)
    }

    currentMonth += 1
    println(s"\n Перехід до місяця $currentMonth")
  }

  def getCurrentMonth: Int = currentMonth

  def assignTeacherToCourse(teacher: Teacher, course: Course): Boolean = {
    course.assignTeacher(teacher)
    println(s" Викладача ${teacher.name} призначено на курс '${course.getTitle}'")
    true
  }

  def assignTeachersToAllCourses(teachers: List[Teacher]): Unit = {
    println("\n=== ПРИЗНАЧЕННЯ ВИКЛАДАЧІВ НА КУРСИ ===")

    val availableCourses = getAvailableCourses

    availableCourses.zipWithIndex.foreach { case (course, index) =>
      val teacherIndex = if (index < teachers.length) index else index % teachers.length
      val teacher = teachers(teacherIndex)
      assignTeacherToCourse(teacher, course)
    }
  }
}
