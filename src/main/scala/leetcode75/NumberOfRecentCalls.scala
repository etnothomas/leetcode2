package leetcode75

import scala.collection.immutable.Queue
import scala.collection.mutable

object  NumberOfRecentCalls extends App {
  class RecentCounter() {

    var queue = mutable.Queue.empty[Int]
    def ping(t: Int): Int = {
      var curr = t
      queue.enqueue(t)
      while (queue.nonEmpty && queue.head < t - 3000){
        curr = queue.dequeue()
      }
      queue.length
    }

  }

  val counter = new RecentCounter()
  val result = counter.ping(100)
  val result2 = counter.ping(300)
  val result3 = counter.ping(400)
  val result4 = counter.ping(4020)
  println(result, result2, result3, result4)

}
