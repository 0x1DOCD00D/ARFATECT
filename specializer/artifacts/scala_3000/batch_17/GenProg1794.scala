package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1794:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((3 == (-1)) match { case true => { val v906: Int = 1; 0 }; case false => n })) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = (((1 < 1) match { case true => (false match { case true => 0; case false => 3 }); case false => y }) + { val v96: Int = { val v260: Int = 7; 7 }; v96 })
  def f3(x: Int, y: Int): Int = h2impl(h1model(x), y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((3 == (-1)) match { case true => (Tuple1[1] match { case Tuple1[v906] => ((v906 == v906) match { case true => 0 }) }); case false => N })] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] = (((1 < 1) match { case true => (false match { case true => 0; case false => 3 }); case false => Y }) + (Tuple1[(Tuple1[7] match { case Tuple1[v260] => ((v260 == v260) match { case true => 7 }) })] match { case Tuple1[v96] => v96 }))
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[H1[X], Y]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[H1[2], Y]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-7)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-10)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= 5]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= (-1)]
