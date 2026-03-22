package leetcode75

object FindDifferenceOfTwoArrays extends App {

  def findDifference(nums1: Array[Int], nums2: Array[Int]): List[List[Int]] = {
    val set1 = nums1.toSet
    val set2 = nums2.toSet
    val list1 = set1.diff(set2).toList
    val list2 = set2.diff(set1).toList
    List(list1, list2)
  }

  val nums1 = Array(1,2,3,3)
  val nums2 = Array(1,1,2,2)
  val result = findDifference(nums1, nums2)
  println(result)

}
