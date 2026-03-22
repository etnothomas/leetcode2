package leetcode75

object ContainerWithMostWater extends App {
  def maxArea(height: Array[Int]): Int = {
    var p1 = 0
    var p2 = height.length - 1
    var maxWater = 0
    while (p1 < p2) {
      if (height(p1) < height(p2)) {
        val curr = height(p1) * (p2 - p1)
        maxWater = Math.max(maxWater, curr)
        p1 += 1
      } else {
        val curr = height(p2) * (p2 - p1)
        maxWater = Math.max(maxWater, curr)
        p2 -= 1
      }
    }
    maxWater
  }

  val result = maxArea(Array(1,1))
  println(result)

}
