package leetcode75

object MaxNumberOfKSumPairs extends App  {

  def maxOperations(nums: Array[Int], k: Int): Int = {
    var p1 = 0
    val numsCur = nums.filter(_ < k).sorted
    var p2 = numsCur.length - 1
    var count = 0
    while (p1 < p2) {
      val res = numsCur(p1) + numsCur(p2)
      if (res == k) {
        count += 1
        p1 += 1
        p2 -= 1
      }
      else if (res < k) p1 += 1
      else p2 -= 1
    }
    count
  }

  //test case 14 should equal 2 pairs
  val result = maxOperations(Array(3,1,3,4,3), 6)
  println(result)


}
