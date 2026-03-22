package leetcode75

object KidsWithGreatestNumberOfCandies extends App {

  def kidsWithCandies(candies: Array[Int], extraCandies: Int): List[Boolean] = {
    val max = candies.max
    candies.map(i => (i + extraCandies) >= max).toList
  }

  val result = kidsWithCandies(Array(2,3,5,1,3), 3)
  println(result)
}
