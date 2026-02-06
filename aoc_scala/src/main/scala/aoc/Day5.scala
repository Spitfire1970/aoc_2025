package aoc

import scala.collection.mutable.ArrayBuffer

object Day5 {
  def main(args: Array[String]): Unit = {
    val rawLines = os.read.lines(os.Path("/Users/spitfire/my_code/aoc/src/main/data/day5.txt"))

    val rangesBuffer = ArrayBuffer.empty[String]
    val itemsBuffer = ArrayBuffer.empty[String]

    var isRangeSection = true

    for (line <- rawLines) {
      if (line.isEmpty) {
        isRangeSection = false
      } else if (isRangeSection) {
        rangesBuffer += line
      } else {
        itemsBuffer += line
      }
    }

    val rangesNum = rangesBuffer.map { x =>
      val parts = x.split('-')
      (parts(0).toLong, parts(1).toLong)
    }.toSeq

    if (rangesNum.isEmpty) {
      println(0)
      return
    }

    val sortedRange = rangesNum.sortBy(_._1)

    val (firstStart, firstEnd) = sortedRange.head
    val initialAcc = (firstStart, firstEnd, firstEnd - firstStart + 1)

    val result = sortedRange.tail.foldLeft(initialAcc) { (acc, cur) =>
      val (accStart, accEnd, currentTotal) = acc
      val (curStart, curEnd) = cur

      if (curStart <= accEnd) {
        val newEnd = math.max(accEnd, curEnd)
        val addedLength = math.max(0L, newEnd - accEnd)
        (accStart, newEnd, currentTotal + addedLength)
      } else {
        val rangeLength = curEnd - curStart + 1
        (curStart, curEnd, currentTotal + rangeLength)
      }
    }

    println(result._3)
  }
}