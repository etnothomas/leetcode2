package leetcode75

object MoveZeroes extends App {

  def moveZeroes(nums: Array[Int]): Unit = {
    var firstZeroPointer = nums.length
    var currentPosition = 0
    while (currentPosition < nums.length) {
      if (nums(currentPosition) == 0 && firstZeroPointer == nums.length) {
        firstZeroPointer = currentPosition
        currentPosition += 1
      } else if (nums(currentPosition) != 0 && firstZeroPointer < currentPosition) {
        val nonZero = nums(currentPosition)
        nums(firstZeroPointer) = nonZero
        nums(currentPosition) = 0
        firstZeroPointer += 1
        currentPosition += 1
      }
      else currentPosition += 1
    }
  }

  val arr = Array(0)
  val result = moveZeroes(arr)
  println(arr.toList)

}
