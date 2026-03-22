package leetcode75

object FindPivotIndex extends App {

  def pivotIndex(nums: Array[Int]): Int = {
    val left = nums.scanLeft(0)(_ + _).take(nums.length)
    val right = nums.scanRight(0)(_ + _).tail
    var p = 0
    var idx = -1
    while (p < nums.length && idx == -1) {
      if (left(p) == right(p)) idx = p
      p += 1
    }
    idx
  }

  val result = pivotIndex(Array(-1,-1,0,0,-1,-1))
  println(result)

}
