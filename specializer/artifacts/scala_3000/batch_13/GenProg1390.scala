package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1390:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v581: Int = h1model((-2)); 3 }) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = { val v896: Int = h1model(7); h2impl((7 - 3), x) }
  def f3(x: Int, y: Int): Int = (-1)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[H1[(-2)]] match { case Tuple1[v581] => ((v581 == v581) match { case true => 3 }) })] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[7]] match { case Tuple1[v896] => ((v896 == v896) match { case true => H2[(7 - 3), X] }) }
  type F3[X <: Int, Y <: Int] = (-1)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-1)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-1)]
