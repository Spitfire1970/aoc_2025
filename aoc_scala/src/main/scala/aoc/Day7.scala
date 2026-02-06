package aoc

import java.util

object Day7 extends App {
  private val rawLines = os.read.lines(os.Path("/Users/spitfire/my_code/aoc/src/main/data/day7.txt"))
  private val hs: util.HashSet[Int] = new util.HashSet
  var res = 0
  hs.add(rawLines.head.indexOf('S'))
  for ((r, i) <- rawLines.tail.zipWithIndex) {
    for ((ch, id) <- r.zipWithIndex) {
      if (ch == '^' && hs.contains(id)) {
        res += 1
        println(i + 1, id)
          hs.remove(id)
          hs.add(id + 1)
          hs.add(id - 1)
      }
    }
  }
  println(rawLines.length)
  println(rawLines(1).length)
  println("hello")
  println(hs.size())
  print(res)
}
