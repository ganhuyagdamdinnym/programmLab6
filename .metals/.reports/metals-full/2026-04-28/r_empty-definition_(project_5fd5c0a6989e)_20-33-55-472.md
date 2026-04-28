error id: file:///C:/Users/user/OneDrive/Desktop/project/task_2/src/main/scala/Main.scala:_empty_/Main.isDaffodilHelper().(remaining)
file:///C:/Users/user/OneDrive/Desktop/project/task_2/src/main/scala/Main.scala
empty definition using pc, found symbol in pc: 
found definition using semanticdb; symbol _empty_/Main.isDaffodilHelper().(remaining)
empty definition using fallback
non-local guesses:

offset: 819
uri: file:///C:/Users/user/OneDrive/Desktop/project/task_2/src/main/scala/Main.scala
text:
```scala
import scala.annotation.tailrec

object Main {

  def main(args: Array[String]): Unit = {
    println("task3")
    println(filterGreaterThanBase(Array(5, 21, 17, 4, 10, 15), 12, Array.empty[Int]).mkString(", "))
    println(isDaffodil(200, 0))
    println(isDaffodil(153, 0))
    println(countLetters("aadabcbbbcc", Map.empty[Char, Int]))
  }

  @tailrec
  def filterGreaterThanBase(arr: Array[Int], base: Int, accumulator: Array[Int]): Array[Int] = {
    if (arr.isEmpty) accumulator
    else {
      val head = arr.head
      val tail = arr.tail
      if (head > base)
        filterGreaterThanBase(tail, base, accumulator :+ head)
      else
        filterGreaterThanBase(tail, base, accumulator)
    }
  }

  @tailrec
  private def isDaffodilHelper(original: Int, remaining: Int, sum: Int): Boolean = {
    if (rema@@ining == 0) sum == original
    else {
      val digit = remaining % 10
      isDaffodilHelper(original, remaining / 10, sum + digit * digit * digit)
    }
  }

  def isDaffodil(n: Int, sum: Int): Boolean = {
    // require(n >= 0 && n < 1000)
    if (n == 0) sum == 0
    else isDaffodilHelper(n, n, 0)
  }

  @tailrec
  def countLetters(str: String, counts: Map[Char, Int]): Map[Char, Int] = {
    if (str.isEmpty) counts
    else {
      val ch = str.head
      val newCount = counts.getOrElse(ch, 0) + 1
      countLetters(str.tail, counts + (ch -> newCount))
    }
  }

}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 