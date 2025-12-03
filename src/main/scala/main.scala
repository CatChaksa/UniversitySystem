package com.university

import com.university.models._
import com.university.services._
import com.university.utils._
import scala.util.Random

object Main {
  def main(args: Array[String]): Unit = {
    println("=== СИСТЕМА УНІВЕРСИТЕТУ ===\n")

    println("=== АКАДЕМІЧНА ІНФОРМАЦІЯ ===")
    println(s"Навчальний рік: ${DateUtils.getCurrentAcademicYear()}")
    println(s"Семестр: ${DateUtils.getSemester()}")
    println(s"Місяці навчання: ${DateUtils.getAcademicMonths().mkString(", ")}")
    println()

    // Ініціалізація платформи
    UniversityPlatform.initialize()

    // Створення адрес
    val address1 = Address("Україна", "Київ")
    val address2 = Address("Україна", "Львів")
    val address3 = Address("Польща", "Варшава")

    // Створення студентів
    val students = List(
      new Student("Іван Петренко", 20, address1, "231", 0.0, 0),
      new Student("Марія Коваль", 19, address2, "241", 0.0, 0),
      new Student("Олександр Бондар", 21, address1, "261", 0.0, 0),
      new Student("Анна Шевченко", 20, address3, "241", 0.0, 0),
      new Student("Петро Мельник", 22, address2, "232", 0.0, 0),
      new Student("Софія Лисенко", 19, address1, "231", 0.0, 0)
    )

    // Видаємо стартові токени студентам
    students.foreach(_.wallet.deposit(Token(100, "UT")))

    // Створення викладачів
    val teachers = List(
      new Teacher("Дмитро Іванов", 45, address1, 0.0),
      new Teacher("Олена Сидорова", 38, address2, 0.0),
      new Teacher("Михайло Коваленко", 50, address3, 0.0)
    )

    // Видаємо токени викладачам
    teachers.foreach(_.wallet.deposit(Token(500, "UT")))

    // Робота з DataList
    val dataList = new DataList()
    teachers.foreach(dataList.addTeacher)

    println("\n" + "=" * 50)
    dataList.displayStudentInfo(students)

    println("\n" + "=" * 50)
    dataList.displayAllTeachers()

    // Розподіл курсів викладачам
    println("\n=== РОЗПОДІЛ КУРСІВ ВИКЛАДАЧАМ ===")
    dataList.assignCoursesToTeachers()

    // Доступні курси
    UniversityPlatform.showAvailableCourses()

    // Студенти купують курси через платформу
    println("\n=== ЗАПИС СТУДЕНТІВ НА КУРСИ ===")
    val availableCourses = UniversityPlatform.getAvailableCourses
    students.foreach { student =>
      val randomCourse = Random.shuffle(availableCourses).head
      UniversityPlatform.enrollStudentInCourse(student, randomCourse)
    }

    // Призначення викладачів на курси
    UniversityPlatform.assignTeachersToAllCourses(teachers)

    val academicMonths = List("Вересень", "Жовтень", "Листопад", "Грудень")

    academicMonths.zipWithIndex.foreach { case (monthName, index) =>
      val monthNumber = index + 1
      println(s"\n🎓 МІСЯЦЬ $monthNumber: $monthName")
      println("=" * 30)

      // Оплата поточного місяця
      UniversityPlatform.processMonthlyPayments()

      // Щомісячний звіт
      UniversityPlatform.getMonthlyDetailedReport()

      // Перехід до наступного місяця
      if (monthNumber < academicMonths.length) {
        UniversityPlatform.advanceToNextMonth()
      }
    }

    println("\n=== ПІДСУМКОВА СТАТИСТИКА УНІВЕРСИТЕТУ ===")
    val uniStats = UniversityPlatform.getUniversityStatistics(students, teachers)
    println(s"Університет: ${uniStats("total_teachers")} викладачів, " +
      s"${uniStats("total_students")} студентів, " +
      s"${uniStats("total_courses")} курсів")
    println(s"Активних курсів: ${uniStats("active_courses")}")
    println(s"Завершено місяців навчання: ${uniStats("current_month")}")

    println("\n=== ФІНАНСОВА ЗВІТНІСТЬ НА КІНЕЦЬ СЕМЕСТРУ ===")
    println("📊 СТУДЕНТИ:")
    students.foreach { student =>
      val initialBalance = 100.0
      val currentBalance = student.wallet.balanceAmount
      val difference = currentBalance - initialBalance
      val change = if (difference >= 0) s"+${"%.2f".format(difference)}" else s"${"%.2f".format(difference)}"
      println(s"   ${student.name}: ${"%.2f".format(currentBalance)} UT ($change)")
    }

    println("\n📊 ВИКЛАДАЧІ:")
    teachers.foreach { teacher =>
      val initialBalance = 500.0
      val currentBalance = teacher.wallet.balanceAmount
      val difference = currentBalance - initialBalance
      val change = if (difference >= 0) s"+${"%.2f".format(difference)}" else s"${"%.2f".format(difference)}"
      println(s"   ${teacher.name}: ${"%.2f".format(currentBalance)} UT ($change)")
    }

    // Вивід інформації про студентів та викладачів
    println("\n" + "=" * 50)
    dataList.displayStudentInfo(students)
    println("\n" + "=" * 50)
    //Зарплата викладача
    teachers.foreach { teacher =>
      teacher.receiveSalary()
    }
    dataList.displayAllTeachers()
  }
}