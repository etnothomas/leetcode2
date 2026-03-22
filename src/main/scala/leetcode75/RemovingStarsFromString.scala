package leetcode75

import scala.collection.mutable
import scala.collection.mutable.Stack

object RemovingStarsFromString extends App {
  def removeStars(s: String): String = {
    val stack = mutable.Stack.empty[Char]
    s.foreach { c =>
      stack.push(c)
    }
    var toPop = 0
    var result = ""
    while (stack.nonEmpty) {
      val pop = stack.pop()
      if (pop == '*') toPop += 1
      else if (toPop > 0) toPop -= 1
      else result = pop.toString + result
    }
    result
  }


  val result = removeStars("leet**cod*e")
  println(result)
}
