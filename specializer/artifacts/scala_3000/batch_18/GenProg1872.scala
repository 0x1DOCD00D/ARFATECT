package arfatect.gen.batch18

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1872:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((true match { case true => 0; case false => (-2) }))) })
  def f1(x: Int, y: Int): Int = (((3 != 2) match { case true => (false match { case true => 7; case false => 7 }); case false => 3 }) match { case 0 => y; case 1 => (-2); case w269 => { val v266: Int = f0((-1), (-1)); (-1) } })
  def f2(x: Int, y: Int): Int = ((((-1) / 0) != 0) match { case true => (y * 2); case false => h2impl((false match { case true => 3; case false => 3 }), 7) })
  def f3(x: Int, y: Int): Int = (((true && true) match { case true => (false match { case true => 7; case false => 0 }); case false => (7 / (-2)) }) % (y match { case 0 => (0 match { case 0 => 7; case 1 => 7; case w17 => 3 }); case 1 => ((-1) * 7); case w695 => (3 - (-1)) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(true match { case true => 0; case false => (-2) })]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((3 != 2) match { case true => (false match { case true => 7; case false => 7 }); case false => 3 })] match { case Tuple1[0] => Y; case Tuple1[1] => (-2); case Tuple1[w269] => (Tuple1[F0[H1, (-1), (-1)]] match { case Tuple1[v266] => ((v266 == v266) match { case true => (-1) }) }) }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (SafeDiv[(-1), 0] != 0) match { case true => (Y * 2); case false => H2[(false match { case true => 3; case false => 3 }), 7] }
  type F3[X <: Int, Y <: Int] = SafeMod[((true && true) match { case true => (false match { case true => 7; case false => 0 }); case false => SafeDiv[7, (-2)] }), (Tuple1[Y] match { case Tuple1[0] => (Tuple1[0] match { case Tuple1[0] => 7; case Tuple1[1] => 7; case Tuple1[w17] => 3 }); case Tuple1[1] => ((-1) * 7); case Tuple1[w695] => (3 - (-1)) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeMod[0, (Tuple1[Y] match { case Tuple1[0] => 7; case Tuple1[1] => (-7); case Tuple1[w695_1] => 4 })]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
