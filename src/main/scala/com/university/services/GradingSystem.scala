package com.university
package com.university.services

object GradingSystem {
  private val gradeRewards: Map[Double, Double] = Map(
    5.0 -> 1.2, 
    4.0 -> 1.0,   
    3.0 -> 0.8, 
    2.0 -> 0.5, 
    1.0 -> 0.0 
  )

  def calculateReward(grade: Double, coursePrice: Double): Double = {
    gradeRewards.getOrElse(grade, 0.0) * coursePrice
  }

  def getGradeDescription(grade: Int): String = grade match {
    case 5 => "відмінно"
    case 4 => "добре"
    case 3 => "задовільно"
    case 2 => "незадовільно"
    case _ => "не оцінено"
  }
}
