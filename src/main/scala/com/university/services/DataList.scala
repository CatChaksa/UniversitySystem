package com.university
package com.university.services

import scala.collection.mutable.ListBuffer
import scala.util.Random
import com.university.models._

class DataList {
  private val teachers: ListBuffer[Teacher] = ListBuffer.empty

  def getTeachers: List[Teacher] = teachers.toList

  def addTeacher(teacher: Teacher): Unit = {
    teachers += teacher
  }

  // Розподіл курсів викладачам
  def assignCoursesToTeachers(): Unit = {
    val marketplaceCourses = UniversityMarketplace.getAvailableCourses
    val random = new Random()

    teachers.foreach { teacher =>
      val coursesCount = random.nextInt(3) + 1
      val randomCourses = Random.shuffle(marketplaceCourses).take(coursesCount)

      randomCourses.foreach(teacher.addCourse)
    }
  }

  def displayAllTeachers(): Unit = {
    println("\n=== ІНФОРМАЦІЯ ПРО ВИКЛАДАЧІВ ===")
    getTeachers.foreach { teacher =>
      println(teacher.displayTeacherInfo())
      if (teacher.getCourses.nonEmpty) {
        println("  Курси:")
        teacher.getCourses.foreach(course => println(s"    - ${course.title}"))
      }
      
      println()
    }
  }

  def displayStudentInfo(students: List[Student]): Unit = {
    println("\n=== ІНФОРМАЦІЯ ПРО СТУДЕНТІВ ===")
    students.foreach { student =>
      println(student.displayStudentInfo())
    }
  }

}
