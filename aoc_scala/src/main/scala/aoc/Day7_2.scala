package aoc

import java.util

object Day7_2 extends App {
  private val rawLines = os.read.lines(os.Path("/Users/spitfire/my_code/aoc/src/main/data/day7.txt"))
  private val rows = rawLines.tail
  private val N = rows.length
  private var cache: util.HashMap[Product2[Int, Int], Long] = new util.HashMap
  private def dfs(tchPos: Int, r: Int): Long = {
    if (cache.containsKey((tchPos, r))) {
      return cache.get((tchPos, r))
    }
    if (r == N) {
      cache.put((tchPos, r), 1)
    }
    else if (rows(r).charAt(tchPos) == '^') {
      cache.put((tchPos, r), dfs(tchPos - 1, r + 1) + dfs(tchPos + 1, r + 1))
    }
    else {
      cache.put((tchPos, r), dfs(tchPos, r + 1))
    }
    cache.get((tchPos, r))
  }

  var res = dfs(rawLines.head.indexOf('S'), 0)

  print(res)
}
