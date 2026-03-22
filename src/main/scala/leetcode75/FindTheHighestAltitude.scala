package leetcode75

object FindTheHighestAltitude extends App {
  def largestAltitude(gain: Array[Int]): Int = {
    var maxAltitude = 0
    var currentAltitude = 0
    var p1 = 0
    while (p1 < gain.length) {
      currentAltitude = currentAltitude + gain(p1)
      maxAltitude = Math.max(currentAltitude, maxAltitude)
      p1 += 1
    }
    maxAltitude
  }

  val result = largestAltitude(Array(-4,-3,-2,-1,4,3,2))
  println(result)
}
