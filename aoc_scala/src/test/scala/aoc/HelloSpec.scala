package aoc

class HelloSpec extends munit.FunSuite {
  test("say hello") {
    assertEquals(Day1.greeting, "hello")
  }
}
