package leetcode75

object ProductOfArrayExceptSelf extends App {

  def productExceptSelf(nums: Array[Int]): Array[Int] = {
    val suffix = nums.reverse.scanLeft(1)(_ * _).reverse.tail
    val prefix = nums.scanLeft(1)(_ * _).dropRight(1)
    suffix.zip(prefix).map{ case (a, b) => a * b}
  }

  val result = productExceptSelf(Array(-1,1,0,-3,3))
  println(result.toList)

}
