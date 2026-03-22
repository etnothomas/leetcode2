package leetcode75

object CanPlaceFlowers extends App {

  def canPlaceFlowers(flowerbed: Array[Int], n: Int): Boolean = {
    var left = 0
    var right = 2
    var places = 0
    val flowerbedExt = 0 +: flowerbed :+ 0
    while (right < flowerbedExt.length) {
      if (flowerbedExt(left) == 0 && flowerbedExt(left + 1) == 0 && flowerbedExt(right) == 0){
        flowerbedExt(left + 1) = 1
        left += 1
        right += 1
        places += 1
      } else {
        left += 1
        right += 1
      }
    }
    places >= n
  }

  val result = canPlaceFlowers(Array(1,0,0,0,0,0,1), 2)
  println(result)

}
