package com.university
package com.university.utils

object ValidationUtils {
  // Коректність ім'я
  def isValidName(name: String): Boolean =
    name != null && name.trim.nonEmpty && name.length >= 2 && name.matches("^[А-Яа-яA-Za-z\\s]+$")

  // Коректність віку
  def isValidAge(age: Int): Boolean =
    age >= 16 && age <= 100

  //Коректність оцінок
  def isValidGrade(grade: Double): Boolean =
    grade >= 0 && grade <= 100

  // Коректність токенів
  def isValidTokenAmount(amount: Double): Boolean =
    amount >= 0

  // Коректність ціни курсу
  def isValidCoursePrice(price: Double): Boolean =
    price > 0

  // Коректність даних студента
  def validateStudentData(name: String, age: Int, grade: Double): List[String] = {
    var errors = List.empty[String]

    if (!isValidName(name)) errors = "Некоректне ім'я" :: errors
    if (!isValidAge(age)) errors = "Некоректний вік" :: errors
    if (!isValidGrade(grade)) errors = "Некоректна оцінка" :: errors

    errors
  }

  // Коректність даних викладача
  def validateTeacherData(name: String, age: Int, salary: Double): List[String] = {
    var errors = List.empty[String]

    if (!isValidName(name)) errors = "Некоректне ім'я" :: errors
    if (!isValidAge(age)) errors = "Некоректний вік" :: errors
    if (salary < 0) errors = "Некоректна зарплата" :: errors

    errors
  }
  
}
