package aoc

object Day6 extends App {
  val rawLines = os.read.lines(os.Path("/Users/spitfire/my_code/aoc/src/main/data/day6.txt"))
  private val ops = rawLines.last.split(' ').filter(_.nonEmpty)
  private val nums = rawLines.dropRight(1).map(_.split(' ').filter(_.nonEmpty).map(_.toLong))
  val res = ops.zipWithIndex.map{ case (op, ind) =>
    f(op, ind)
  }.sum

  private def f(op:String, ind: Int): Long = {
    if (op == "*") {
      nums.map(_(ind)).product
    }
    else {
      nums.map(_(ind)).sum
    }
  }

  println(res)
}
