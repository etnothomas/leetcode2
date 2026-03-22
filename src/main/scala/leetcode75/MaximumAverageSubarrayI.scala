package leetcode75

object MaximumAverageSubarrayI extends App {

  def findMaxAverage(nums: Array[Int], k: Int): Double = {
    var p1 = 1
    var p2 = k
    var maxSum = nums.take(k).sum
    var currentSum = nums.take(k).sum
    while (p2 < nums.length){
      currentSum -= nums(p1 - 1)
      currentSum += nums(p2)
      maxSum = Math.max(currentSum, maxSum)
      p1 += 1
      p2 += 1
    }
    maxSum.toDouble / k
  }

  val result = findMaxAverage(Array(5), 1)
  println(result)

}
