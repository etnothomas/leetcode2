package leetcode75

object LongestSubarrayOfOnesAfterDeletingOneElement extends App {

  def longestSubarray(nums: Array[Int]): Int = {
    var p1 = 0
    var p2 = 0
    var zeroes = 0
    var currentArraySize = 0
    var maxArraySize = 0
    while (p2 < nums.length){
      if (zeroes > 1) {
        maxArraySize = Math.max(currentArraySize, maxArraySize)
        currentArraySize = if (nums(p1) == 1) currentArraySize - 1 else currentArraySize
        zeroes = if (nums(p1) == 0) zeroes - 1 else zeroes
        p1 += 1
      }
      else if (nums(p2) == 0) {
        zeroes += 1
        p2 += 1
      } else {
        p2 += 1
        currentArraySize += 1
      }
    }
    val result = Math.max(currentArraySize, maxArraySize)
    if (result == nums.length) result - 1
    else result
  }

  val result = longestSubarray(Array(1,1,1))
  println(result)

}
