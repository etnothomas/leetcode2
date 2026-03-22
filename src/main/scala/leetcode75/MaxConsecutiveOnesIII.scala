package leetcode75

object MaxConsecutiveOnesIII extends App {
  def longestOnes(nums: Array[Int], k: Int): Int = {
    val arr = nums
    var p1 = 0
    var p2 = 0
    var zeroes = 0
    var currSum = 0
    var maxSum = 0
    while (p2 < arr.length) {
      if (zeroes > k) {
        p1 += 1
        zeroes = if (arr(p1 - 1) == 0) zeroes - 1 else zeroes
        maxSum = Math.max(maxSum, currSum)
        currSum -= 1
      }
      else if (arr(p2) == 0 && zeroes == k) {
        zeroes = if (arr(p1) == 0) zeroes - 1 else zeroes
        maxSum = Math.max(maxSum, currSum)
        currSum -= 1
        p1 += 1
      }
      else if (arr(p2) == 0){
        zeroes += 1
        currSum += 1
        p2 += 1
      }
      else {
        p2 += 1
        currSum += 1
      }
    }
    Math.max(maxSum, currSum)
  }

  val result = longestOnes(Array(0,0,0,1), k = 4)
  //val result = longestOnes(Array(0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1), k = 3)
  //val result = longestOnes(Array(1,1,1,0,0,0,1,1,1,1,0), k = 2)
  //val result = longestOnes(Array(1, 0, 1, 0), k = 1)
  println(result)

}
