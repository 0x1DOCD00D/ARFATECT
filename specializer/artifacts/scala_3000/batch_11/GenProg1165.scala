package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1165:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 2) })
  def f1(x: Int, y: Int): Int = 3
  def f2(x: Int, y: Int): Int = (h2impl((0 match { case 0 => (-2); case 1 => 7 }), x) match { case 0 => y; case 1 => (h1model(0) / h1model((-1))); case w159 => f1((7 + 0), (0 % 0)) })
  def f3(x: Int, y: Int): Int = { val v712: Int = f0(x, f1((-1), 2)); ((2 match { case 0 => (-1); case 1 => 1; case w102 => 1 }) match { case 0 => 0; case 1 => h1model((-2)); case w438 => (1 / 3) }) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 2] }
  type F1[X <: Int, Y <: Int] = 3
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[(0 match { case 0 => (-2); case 1 => 7 }), X]] match { case Tuple1[0] => Y; case Tuple1[1] => SafeDiv[H1[0], H1[(-1)]]; case Tuple1[w159] => F1[(7 + 0), SafeMod[0, 0]] }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F0[X, F1[(-1), 2]]] match { case Tuple1[v712] => ((v712 == v712) match { case true => (Tuple1[(Tuple1[2] match { case Tuple1[0] => (-1); case Tuple1[1] => 1; case Tuple1[w102] => 1 })] match { case Tuple1[0] => 0; case Tuple1[1] => H1[(-2)]; case Tuple1[w438] => SafeDiv[1, 3] }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[(-2)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 1]
