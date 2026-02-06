package aoc

object Day4 {
  def main(args: Array[String]): Unit = {
    val rawLines = os.read.lines(os.Path("/Users/spitfire/my_code/aoc/src/main/data/day4.txt"))
    val lines = rawLines.map(_.toArray).toArray
    val n = lines.length
    val m = lines(0).length
    var res = 0
    var changed = true

    while (changed) {
      changed = false
      for (i <- 0 until n) {
        for (j <- 0 until m) {
          if (lines(i)(j) == '@') {
            var count = 0
            for (dx <- Seq(-1, 0, 1)) {
              for (dy <- Seq(-1, 0, 1)) {
                val x = dx + i
                val y = dy + j
                if (dx != 0 || dy != 0) {
                  if (x >= 0 && x < n && y >= 0 && y < m && lines(x)(y) == '@') {
                    count = count + 1
                  }
                }
              }
            }
            if (count < 4) {
              lines(i)(j) = '.'
              changed = true
              res = res + 1
            }
          }
        }
      }
    }

    println(res)
  }
}