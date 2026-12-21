package arfatect.gen.batch18

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1874:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 3) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = f1((y * y), { val v232: Int = h1model(0); v232 })
  def f3(x: Int, y: Int): Int = (x + { val v564: Int = (true match { case true => 0; case false => 3 }); { val v955: Int = 0; 2 } })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 3] }
  type F1[X <: Int, Y <: Int] = X
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F1[(Y * Y), (Tuple1[H1[0]] match { case Tuple1[v232] => ((v232 == v232) match { case true => v232 }) })]
  type F3[X <: Int, Y <: Int] = (X + (Tuple1[(true match { case true => 0; case false => 3 })] match { case Tuple1[v564] => (Tuple1[0] match { case Tuple1[v955] => ((v955 == v955) match { case true => 2 }) }) }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 4
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 2]
  val closedCheck2 = summon[F3[2, 1] =:= 4]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 4]
  val rtloCheck1 = summon[Resf3_0[0] =:= 4]
  val rtloCheck2 = summon[Resf3_0[1] =:= 4]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
