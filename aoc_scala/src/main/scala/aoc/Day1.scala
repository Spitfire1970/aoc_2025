package aoc

import os._

object Day1 extends App {
  def processOp(op: String): (Char, Int) = {
    val dir = op.head
    val num = op.tail.toInt
    (dir, num)
  }

  val res = os.read(os.Path("/Users/spitfire/my_code/aoc/src/main/data/day1_1.txt"))
    .split('\n')
    .foldLeft((50, 0)) { case ((pos, count), cur) =>
      val (dir, n) = processOp(cur)

      val (nextPos, zeros) = if (dir == 'R') {
        val next = (pos + n) % 100
        val zeros = (pos + n) / 100
        (next, zeros)
      } else {
        val next = ((pos - n) % 100 + 100) % 100
        val zeros = if (pos == 0) {
          n / 100
        } else if (n >= pos) {
          1 + (n - pos) / 100
        } else {
          0
        }
        (next, zeros)
      }

      (nextPos, count + zeros)
    }

  println(res._2)
}