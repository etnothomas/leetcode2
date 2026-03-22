package leetcode75

import scala.collection.mutable

object UniqueNumberOfOccurences extends App {

  def uniqueOccurrences(arr: Array[Int]): Boolean = {
    val map = mutable.Map.empty[Int, Int]
    arr.map{ i =>
      map.get(i) match {
        case Some(value) => map.put(i, value + 1)
        case None => map.put(i, 1)
      }
    }
    map.values.size != map.values.toSet.size
  }

}
