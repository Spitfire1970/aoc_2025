package aoc

object Day6_2 extends App {
  val rawLines = os.read.lines(os.Path("/Users/spitfire/my_code/aoc/src/main/data/day6.txt"))

  val maxWidth = rawLines.map(_.length).max
  val cols = rawLines.map(_.padTo(maxWidth, ' ')).transpose
  var grandTotal: Long = 0
  var currentBlockNums = List.empty[Long]
  var currentBlockOp: Option[Char] = None

  for (col <- cols) {
    val opChar = col.last
    val digits = col.dropRight(1).filter(_.isDigit)

    val isSeparator = digits.isEmpty && opChar == ' '

    if (isSeparator) {
      if (currentBlockNums.nonEmpty) {
        grandTotal += solve(currentBlockNums, currentBlockOp)
        currentBlockNums = List.empty
        currentBlockOp = None
      }
    } else {
      if (opChar != ' ') currentBlockOp = Some(opChar)
      if (digits.nonEmpty) {
        currentBlockNums = currentBlockNums :+ digits.mkString.toLong
      }
    }
  }

  if (currentBlockNums.nonEmpty) {
    grandTotal += solve(currentBlockNums, currentBlockOp)
  }

  println(grandTotal)

  def solve(nums: List[Long], op: Option[Char]): Long = op match {
    case Some('*') => nums.product
    case _         => nums.sum
  }
}