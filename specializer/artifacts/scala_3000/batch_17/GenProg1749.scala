package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1749:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = { val v642: Int = h2impl(x, f0(7, (-1))); (h2impl(0, 2) * h2impl(2, 0)) }
  def f2(x: Int, y: Int): Int = (1 % (0 match { case 0 => h2impl(0, 1); case 1 => x; case w770 => { val v130: Int = (-1); 0 } }))
  def f3(x: Int, y: Int): Int = ((((-1) <= 2) match { case true => y; case false => x }) / (y / x))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[X, F0[7, (-1)]]] match { case Tuple1[v642] => ((v642 == v642) match { case true => (H2[0, 2] * H2[2, 0]) }) }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[1, (Tuple1[0] match { case Tuple1[0] => H2[0, 1]; case Tuple1[1] => X; case Tuple1[w770] => (Tuple1[(-1)] match { case Tuple1[v130] => ((v130 == v130) match { case true => 0 }) }) })]
  type F3[X <: Int, Y <: Int] = SafeDiv[(((-1) <= 2) match { case true => Y; case false => X }), SafeDiv[Y, X]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeDiv[Y, SafeDiv[Y, 2]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
