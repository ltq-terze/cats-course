package part2abstractMath
import cats._
import cats.implicits._
object Semigroups {

  // Semigroups COMBINE elements of the same type
  val naturalIntSemigroup = Semigroup[Int]
  val intCombination = naturalIntSemigroup.combine(2, 46)


  val naturalStringSemigroup = Semigroup[String]
  val naturalCombination = naturalStringSemigroup.combine("I love ", "Cats")

  def reduceInts(list: List[Int]): Int = list.reduce(naturalIntSemigroup.combine)
  def reduceStrings(list: List[String]): String = list.reduce(naturalStringSemigroup.combine)

  def reduceThings[T](list: List[T])(implicit semigroup: Semigroup[T]): T = list.reduce(semigroup.combine)
  def main(args: Array[String]): Unit = {
    println(intCombination)
    println(naturalCombination)

    val numbers = (1 to 10).toList
    val strings = List("I'm ", "starting ", "to ", "like ", "semigroups ")
    println(reduceInts(numbers))
    println(reduceStrings(strings))
  }

}
