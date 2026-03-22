package leetcode75

object StringCompression extends App {

  def compress(chars: Array[Char]): Int = {
    var p1 = 0
    var p2 = 0
    var currCharIdx = 0
    while (p2 < chars.length){
      if (p2 == chars.length - 1 && chars(p1) == chars(p2) && (p2) - p1 > 0) {
        chars(currCharIdx) = chars(p1)
        (p2 - p1 + 1).toString.toList.foreach { c =>
          chars(currCharIdx + 1) = c
          currCharIdx += 1
        }
        currCharIdx += 1
        p2 += 1
      }
      else if (p2 == chars.length - 1 && chars(p1) == chars(p2) && (p2) - p1 <= 0){
        chars(currCharIdx) = chars(p1)
        currCharIdx += 1
        p2 += 1
      }
      else if (chars(p1) != chars(p2) && (p2 - p1) > 1){
        chars(currCharIdx) = chars(p1)
        (p2 - p1).toString.toList.foreach{c =>
          chars(currCharIdx + 1) = c
          currCharIdx += 1
        }
        currCharIdx += 1
        p1 = p2
      }
      else if (chars(p1) != chars(p2) && (p2 - p1) <= 1){
        chars(currCharIdx) = chars(p1)
        currCharIdx += 1
        p1 = p2
      }
      else {
        p2 += 1
      }
    }
    currCharIdx
  }

  val arr = Array('a', 'b', 'c')
  val arr1 = Array('a', 'a', 'a', 'a', 'a', 'b', 'b', 'c', 'c')
  val arr2 = Array.fill(3)('a') ++ Array.fill(2)('b') ++ Array.fill(2)('a')
  val result = compress(arr)
  println(result, arr.take(result).mkString(","))

}
