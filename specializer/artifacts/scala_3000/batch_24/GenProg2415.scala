package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2415:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((false match { case true => 1; case false => 7 }) % h1model(1))) })
  def f1(x: Int, y: Int): Int = ((y + { val v126: Int = 0; 7 }) * { val v661: Int = ((-2) match { case 0 => 3; case 1 => 7; case w348 => 7 }); f0(0, 3) })
  def f2(x: Int, y: Int): Int = (((true match { case true => (-2); case false => 2 }) match { case 0 => (2 match { case 0 => 1; case 1 => (-1); case w84 => 0 }); case 1 => { val v187: Int = 0; 2 }; case w418 => (1 / 7) }) % f0(f0(0, (-2)), { val v636: Int = 1; 1 }))
  def f3(x: Int, y: Int): Int = x

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), SafeMod[(false match { case true => 1; case false => 7 }), H1[1]]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((Y + (Tuple1[0] match { case Tuple1[v126] => ((v126 == v126) match { case true => 7 }) })) * (Tuple1[(Tuple1[(-2)] match { case Tuple1[0] => 3; case Tuple1[1] => 7; case Tuple1[w348] => 7 })] match { case Tuple1[v661] => F0[H1, 0, 3] }))
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[(Tuple1[(true match { case true => (-2); case false => 2 })] match { case Tuple1[0] => (Tuple1[2] match { case Tuple1[0] => 1; case Tuple1[1] => (-1); case Tuple1[w84] => 0 }); case Tuple1[1] => (Tuple1[0] match { case Tuple1[v187] => ((v187 == v187) match { case true => 2 }) }); case Tuple1[w418] => SafeDiv[1, 7] }), F0[H1, F0[H1, 0, (-2)], (Tuple1[1] match { case Tuple1[v636] => ((v636 == v636) match { case true => 1 }) })]]
  type F3[X <: Int, Y <: Int] = X
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
