object Day2 {

  def main(args: Array[String]): Unit = {
    val ranges = os.read(os.Path("/Users/spitfire/my_code/aoc/src/main/data/day2.txt"))
      .split(',')

    solve(ranges)
  }

  def solve(ranges: Array[String]): Unit = {
    println("--- Processing Ranges ---")

    val totalSum = ranges
      .map(_.trim)
      .filter(_.nonEmpty)
      .map(parseRange)
      .flatMap { case (start, end) =>
        (start to end).filter(isRepeatedPattern)
      }
      .sum

    println(s"Total Sum of Invalid IDs: $totalSum")
  }

  def parseRange(rangeStr: String): (Long, Long) = {
    val parts = rangeStr.split('-')
    (parts(0).toLong, parts(1).toLong)
  }

  def isRepeatedPattern(n: Long): Boolean = {
    val s = n.toString
    val len = s.length

    (1 to len / 2).exists { l =>
      if (len % l == 0) {
        val unit = s.substring(0, l)
        val repetitions = len / l
        unit * repetitions == s
      } else {
        false
      }
    }
  }
}