package arfatect.gen.batch12

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1255:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 1) })
  def f1(x: Int, y: Int): Int = (h2impl(y, (0 + 0)) match { case 0 => y; case 1 => f0((7 / 7), (7 match { case 0 => 3; case 1 => 1; case w578 => (-1) })); case w965 => h2impl((0 match { case 0 => 3; case 1 => (-1) }), ((-2) - 1)) })
  def f2(x: Int, y: Int): Int = ((f1(2, (-1)) * y) / (((-1) <= 2) match { case true => { val v185: Int = 1; 3 }; case false => y }))
  def f3(x: Int, y: Int): Int = (1 + { val v173: Int = x; (false match { case true => 1; case false => (-1) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 1] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[Y, (0 + 0)]] match { case Tuple1[0] => Y; case Tuple1[1] => F0[SafeDiv[7, 7], (Tuple1[7] match { case Tuple1[0] => 3; case Tuple1[1] => 1; case Tuple1[w578] => (-1) })]; case Tuple1[w965] => H2[(0 match { case 0 => 3; case 1 => (-1) }), ((-2) - 1)] }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(F1[H2, 2, (-1)] * Y), (((-1) <= 2) match { case true => (Tuple1[1] match { case Tuple1[v185] => ((v185 == v185) match { case true => 3 }) }); case false => Y })]
  type F3[X <: Int, Y <: Int] = (1 + (Tuple1[X] match { case Tuple1[v173] => (false match { case true => 1; case false => (-1) }) }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
