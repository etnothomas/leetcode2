package leetcode75

object ReverseWordsInAString extends App {
  def reverseWords(s: String): String = {
    val tokens = s.split(" ").filter(_ != "")
    reverse(tokens.toList)
  }.mkString(" ").trim

  private def reverse(tokens: List[String]): List[String] = {
    if (tokens.isEmpty) List()
    else reverse(tokens.tail) :+ tokens.head
  }

  val result = reverseWords("a good   example")
  println(result)
}
