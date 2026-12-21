package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2407:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = 7
  def f2(x: Int, y: Int): Int = (f1((false match { case true => (-1); case false => 0 }), 3) % { val v4: Int = (0 match { case 0 => (-2); case 1 => 2; case w309 => 7 }); ((-1) match { case 0 => 0; case 1 => (-1); case w645 => 1 }) })
  def f3(x: Int, y: Int): Int = h2impl(((3 + 0) match { case 0 => 2; case 1 => 0; case w780 => f1((-1), 7) }), ((3 == 0) match { case true => x; case false => y }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] = 7
  type F2[X <: Int, Y <: Int] = SafeMod[F1[(false match { case true => (-1); case false => 0 }), 3], (Tuple1[(Tuple1[0] match { case Tuple1[0] => (-2); case Tuple1[1] => 2; case Tuple1[w309] => 7 })] match { case Tuple1[v4] => (Tuple1[(-1)] match { case Tuple1[0] => 0; case Tuple1[1] => (-1); case Tuple1[w645] => 1 }) })]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(Tuple1[(3 + 0)] match { case Tuple1[0] => 2; case Tuple1[1] => 0; case Tuple1[w780] => F1[(-1), 7] }), ((3 == 0) match { case true => X; case false => Y })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[7, Y]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 20]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 20]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 20]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 23]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 21]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 20]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 17]
