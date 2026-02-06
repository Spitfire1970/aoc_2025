object Day3 {

  def main(args: Array[String]): Unit = {
    val lines = os.read.lines(os.Path("/Users/spitfire/my_code/aoc/src/main/data/day3.txt"))

    solve(lines)
  }

  def solve(lines: IndexedSeq[String]): Unit = {

    val totalJoltage = lines
      .map(calculateMaxJoltage)
      .sum

    println(s"Total Output Joltage: $totalJoltage")
  }

  def calculateMaxJoltage(bank: String): Long = {
    val k = 12
    val n = bank.length

    var currentIdx = -1
    val result = new StringBuilder(k)

    for (remaining <- k until 0 by -1) {
      val searchEnd = n - remaining
      val searchStart = currentIdx + 1

      var maxChar = '/'
      var maxPos = -1

      for (i <- searchStart to searchEnd) {
        val c = bank(i)
        if (c > maxChar) {
          maxChar = c
          maxPos = i
        }
      }

      result.append(maxChar)
      currentIdx = maxPos
    }

    result.toString.toLong
  }
}