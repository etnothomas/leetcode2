package leetcode75

object MergeStringsAlternately extends App {
  def mergeAlternately(word1: String, word2: String): String = {
    if (word1.isEmpty && word2.isEmpty) ""
    else if (word1.isEmpty) word2 + mergeAlternately("", "")
    else if (word2.isEmpty) word1 + mergeAlternately("", "")
    else word1.head.toString + mergeAlternately(word2, word1.tail)
  }

  val result = mergeAlternately("ab", "pqrs")
  println(result)

}
