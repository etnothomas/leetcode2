package leetcode75

object MaximumNumberOfVowelsInSubstring extends App {
  def maxVowels2(s: String, k: Int): Int = {

    val vowels = List('a', 'e', 'i', 'o', 'u')

    s.sliding(k).map{ substring =>
      substring.toList.foldLeft(0) { (count, char) =>
        if (vowels.contains(char)) count + 1
        else count
      }
    }.max

  }

  def maxVowels(s: String, k: Int): Int = {
    val vowels = List('a', 'e', 'i', 'o', 'u')

    var p1 = 1
    var p2 = k
    var currCount = (0 until k).foldLeft(0)((count, idx) => if (vowels.contains(s(idx))) count + 1 else count)
    var maxCount = currCount
    while (p2 < s.length) {
      currCount = if (vowels.contains(s(p2))) currCount + 1 else currCount
      currCount = if (vowels.contains(s(p1 - 1))) currCount - 1 else currCount
      maxCount = Math.max(maxCount, currCount)
      p1 += 1
      p2 += 1
    }
    maxCount
  }

  val result = maxVowels("aeiou", 2)
  println(result)
}
