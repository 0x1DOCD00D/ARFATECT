package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0026:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(h1model((-2)))) })
  def f1(x: Int, y: Int): Int = h2impl(f0(h1model(2), (true match { case true => 0; case false => 7 })), (f0((-2), (-2)) match { case 0 => (true match { case true => 3; case false => (-2) }); case 1 => y }))
  def f2(x: Int, y: Int): Int = (((-2) % 7) match { case 0 => 0; case 1 => ((0 match { case 0 => 7; case 1 => (-2); case w671 => 1 }) % (true match { case true => 0; case false => 3 })); case w834 => 3 })
  def f3(x: Int, y: Int): Int = ((-2) * (x / { val v414: Int = 1; (-2) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[H1[(-2)]]] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[F0[H1, H1[2], (true match { case true => 0; case false => 7 })], (F0[H1, (-2), (-2)] match { case 0 => (true match { case true => 3; case false => (-2) }); case 1 => Y })]
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[SafeMod[(-2), 7]] match { case Tuple1[0] => 0; case Tuple1[1] => SafeMod[(Tuple1[0] match { case Tuple1[0] => 7; case Tuple1[1] => (-2); case Tuple1[w671] => 1 }), (true match { case true => 0; case false => 3 })]; case Tuple1[w834] => 3 }
  type F3[X <: Int, Y <: Int] = ((-2) * SafeDiv[X, (Tuple1[1] match { case Tuple1[v414] => ((v414 == v414) match { case true => (-2) }) })])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
