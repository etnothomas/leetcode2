package dynamicprogramming

object EditDistance extends App {
  def minDistance(word1: String, word2: String): Int = {
    var minDistArr = Array.ofDim[Int](word1.length + 2, word2.length + 2)
    for (i <- 0 to word1.length; j <- 0 to word2.length){
      if (i == 0  || j == 0) minDistArr(i)(j) = i + j
      else if (word1(i - 1).equals(word2(j - 1))) minDistArr(i)(j) = minDistArr(i-1)(j-1)
      else minDistArr(i)(j) = 1 + (minDistArr(i-1)(j-1) min minDistArr(i-1)(j) min minDistArr(i)(j-1))
    }
    minDistArr(word1.length)(word2.length)
  }

  val result = minDistance("word1", "word2")
  println(result)
}
