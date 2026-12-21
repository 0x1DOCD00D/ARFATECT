package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2477:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((1 <= (-2)) match { case true => (7 + 0); case false => 3 })) })
  def f1(x: Int, y: Int): Int = h2impl(((1 < 7) match { case true => (true match { case true => (-2); case false => 0 }); case false => (true match { case true => (-1); case false => (-1) }) }), (((-1) < 0) match { case true => y; case false => 2 }))
  def f2(x: Int, y: Int): Int = (h2impl({ val v882: Int = 1; 0 }, (7 match { case 0 => 2; case 1 => (-2); case w819 => (-2) })) % x)
  def f3(x: Int, y: Int): Int = (f0({ val v504: Int = 0; 1 }, ((-1) * 1)) - { val v4: Int = 1; 0 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((1 <= (-2)) match { case true => (7 + 0); case false => 3 })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[((1 < 7) match { case true => (true match { case true => (-2); case false => 0 }); case false => (true match { case true => (-1); case false => (-1) }) }), (((-1) < 0) match { case true => Y; case false => 2 })]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[H2[(Tuple1[1] match { case Tuple1[v882] => ((v882 == v882) match { case true => 0 }) }), (Tuple1[7] match { case Tuple1[0] => 2; case Tuple1[1] => (-2); case Tuple1[w819] => (-2) })], X]
  type F3[X <: Int, Y <: Int] = (F0[(Tuple1[0] match { case Tuple1[v504] => ((v504 == v504) match { case true => 1 }) }), ((-1) * 1)] - (Tuple1[1] match { case Tuple1[v4] => ((v4 == v4) match { case true => 0 }) }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 3
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 3]
  val closedCheck1 = summon[F3[0, 1] =:= 3]
  val closedCheck2 = summon[F3[2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[4] =:= 3]
