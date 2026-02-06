package aoc

import scala.collection.mutable

object Day8 extends App{
  private val rawLines = os.read.lines(os.Path("/Users/spitfire/my_code/aoc/src/main/data/day8.txt")).map(_.split(',').map(_.toInt))
  val hs: mutable.HashMap[Array[Int], Int] = new mutable.HashMap()
  val groups: mutable.HashMap[Int, Int]
  val i: Int = 0
  for ((point1, ind1) <- rawLines.zipWithIndex) {
    for ((point2, ind2) <- rawLines.zipWithIndex) {
      if (ind1 != ind2) {
        if (point1 )
      }
    }
  }
}
