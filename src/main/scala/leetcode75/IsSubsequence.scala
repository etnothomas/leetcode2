package leetcode75

object IsSubsequence extends App {

  def isSubsequence(s: String, t: String): Boolean = {
    if (s.isEmpty) true
    else if (t.isEmpty) false
    else if (s.head == t.head) isSubsequence(s.tail, t.tail)
    else isSubsequence(s, t.tail)
  }

  val result = isSubsequence("abc", "aaaaaaa")
  println(result)

}
