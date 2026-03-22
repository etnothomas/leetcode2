package leetcode75

object ReverseVowels extends App {

  def reverseVowels(s: String): String = {
    val sArray = s.toArray
    val vowels = List('a', 'e', 'i', 'o','u', 'A', 'E', 'I', 'O', 'U')
    var p1 = 0
    var p2 = s.length - 1
    while (p1 < p2){
      if (vowels.contains(sArray(p1)) && vowels.contains(sArray(p2))) {
        val first = sArray(p1)
        val second = sArray(p2)
        sArray(p1) = second
        sArray(p2) = first
        p1 += 1
        p2 -= 1
      }
      else if (vowels.contains(sArray(p1))) {
        p2 -= 1
      }
      else if (vowels.contains(sArray(p2))){
        p1 += 1
      } else {
        p1 += 1
        p2 -= 1
      }
    }
    sArray.mkString
  }

  val result = reverseVowels("q1")
  println(result)

}
