package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0121:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((3 < 2) match { case true => h1model((-2)); case false => a })) })
  def f1(x: Int, y: Int): Int = h2impl(0, ((1 < 7) match { case true => (false match { case true => 2; case false => 7 }); case false => x }))
  def f2(x: Int, y: Int): Int = ((f0(2, 0) / { val v118: Int = 7; 0 }) match { case 0 => (-2); case 1 => y })
  def f3(x: Int, y: Int): Int = { val v138: Int = x; ((false || false) match { case true => (7 + 0); case false => { val v555: Int = 7; 0 } }) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), ((3 < 2) match { case true => H1[(-2)]; case false => A })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[0, ((1 < 7) match { case true => (false match { case true => 2; case false => 7 }); case false => X })]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = SafeDiv[F0[H1, 2, 0], (Tuple1[7] match { case Tuple1[v118] => ((v118 == v118) match { case true => 0 }) })] match { case 0 => (-2); case 1 => Y }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[v138] => ((false || false) match { case true => (7 + 0); case false => (Tuple1[7] match { case Tuple1[v555] => ((v555 == v555) match { case true => 0 }) }) }) }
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
