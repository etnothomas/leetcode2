package leetcode75

object IncreasingTripletSubsequence extends App {

  def increasingTriplet(nums: Array[Int]): Boolean = {
    var smallest = Int.MaxValue
    var secondSmallest = Int.MaxValue
    var found = false
    var p = 0
    while (p < nums.length && !found){
      if (nums(p) < smallest) {
        smallest = nums(p)
        secondSmallest = Int.MaxValue
        p += 1
      }
      else if (nums(p) < secondSmallest && nums(p) > smallest) {
        secondSmallest = nums(p)
        val (_, after) = nums.splitAt(p)
        if (after.max > secondSmallest) found = true
        else p += 1
      }
      else p += 1
    }
    found
  }

  val result = increasingTriplet(Array(1,1,-2,6))
  println(result)

}
