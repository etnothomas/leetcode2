package leetcode75

object GreatestCommonDivisorOfStrings extends App {
  def gcdOfStrings(str1: String, str2: String): String = {
    def f(str1: String, str2: String): String = {
      if (str1.isEmpty) str2
      else if (!str1.contains(str2) && !str2.contains(str1)) ""
      else if (str1.length >= str2.length) gcdOfStrings(subtract(str1, str2), str2)
      else gcdOfStrings(subtract(str2, str1), str1)
    }
    f(str1, str2)
  }

  def subtract(str1: String, str2: String): String = {
    val idx = str1.indexOf(str2)
    if (idx > 0) str1.dropRight(str2.length )
    else str1.drop(str2.length)
  }

  val result = gcdOfStrings("abcabc", "abc")
  println(result)
}
