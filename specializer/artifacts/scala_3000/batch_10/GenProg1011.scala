package arfatect.gen.batch10

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1011:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v222: Int = (0 + 0); (true match { case true => 0; case false => 7 }) }) })
  def f1(x: Int, y: Int): Int = (true match { case true => (x / h1model((-2))); case false => f0(7, y) })
  def f2(x: Int, y: Int): Int = (((true || true) match { case true => 7; case false => (0 match { case 0 => 3; case 1 => 2; case w504 => (-1) }) }) match { case 0 => ((!true) match { case true => (0 % 1); case false => (3 % (-2)) }); case 1 => y; case w611 => 7 })
  def f3(x: Int, y: Int): Int = ({ val v349: Int = f2(1, 1); { val v586: Int = (-2); 1 } } * y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(0 + 0)] match { case Tuple1[v222] => ((v222 == v222) match { case true => (true match { case true => 0; case false => 7 }) }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = true match { case true => SafeDiv[X, H1[(-2)]]; case false => F0[7, Y] }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[((true || true) match { case true => 7; case false => (Tuple1[0] match { case Tuple1[0] => 3; case Tuple1[1] => 2; case Tuple1[w504] => (-1) }) })] match { case Tuple1[0] => (![true] match { case true => SafeMod[0, 1]; case false => SafeMod[3, (-2)] }); case Tuple1[1] => Y; case Tuple1[w611] => 7 }
  type F3[X <: Int, Y <: Int] = ((Tuple1[F2[1, 1]] match { case Tuple1[v349] => ((v349 == v349) match { case true => (Tuple1[(-2)] match { case Tuple1[v586] => ((v586 == v586) match { case true => 1 }) }) }) }) * Y)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (1 * Y)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 1]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
