package part2abstractMath

import scala.util.Try

object Functors {

  val aModifiedList = List(1,2,3).map(_ + 1)
  val aModifiedOption = Option(2).map(_ + 1)
  val aModifiedTry = Try(42).map(_ + 1)

  trait MyFunctor[F[_]] {
    def map[A, B](initialValue: F[A])(f: A => B): F[B]
  }

  import cats.Functor
  import cats.instances.list._ // includes Functor[List]
  val listFunctor = Functor[List]
  val incrementedNubmers = listFunctor.map(List(1,2,3))(_ + 1)

  import cats.instances.option._
  val optionFunctor = Functor[Option]
  val incrementedOotion = optionFunctor.map(Option(2))(_ + 1) // Some(3)

  import cats.instances.try_._
  val anIncrementedTry = Functor[Try].map(Try(42))(_ + 1)

  //generalize
  def do10x[F[_]](container: F[Int])(implicit functor: Functor[F]): F[Int] = functor.map(container)(_ * 10)

  def main(args: Array[String]): Unit = {
    println(do10x(Try(1)))
    println(do10x(Option(2)))
  }

}
