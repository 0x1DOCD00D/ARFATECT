package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0362:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v539: Int = (1 % 0); v539 }) })
  def f1(x: Int, y: Int): Int = ((x * h2impl(7, (-1))) match { case 0 => 0; case 1 => { val v778: Int = y; (7 % 1) }; case w414 => f0((true match { case true => 1; case false => 0 }), h2impl(3, 1)) })
  def f2(x: Int, y: Int): Int = f0(h2impl(0, { val v362: Int = 0; (-2) }), { val v76: Int = (true match { case true => 0; case false => 0 }); 3 })
  def f3(x: Int, y: Int): Int = 0

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[SafeMod[1, 0]] match { case Tuple1[v539] => ((v539 == v539) match { case true => v539 }) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(X * H2[7, (-1)])] match { case Tuple1[0] => 0; case Tuple1[1] => (Tuple1[Y] match { case Tuple1[v778] => SafeMod[7, 1] }); case Tuple1[w414] => F0[(true match { case true => 1; case false => 0 }), H2[3, 1]] }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H2[0, (Tuple1[0] match { case Tuple1[v362] => ((v362 == v362) match { case true => (-2) }) })], (Tuple1[(true match { case true => 0; case false => 0 })] match { case Tuple1[v76] => 3 })]
  type F3[X <: Int, Y <: Int] = 0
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
