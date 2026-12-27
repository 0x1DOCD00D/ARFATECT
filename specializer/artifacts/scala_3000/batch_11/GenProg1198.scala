package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1198:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model(0) match { case 0 => (-2); case 1 => h1model(0) })) })
  def f1(x: Int, y: Int): Int = ({ val v345: Int = x; 7 } / { val v245: Int = h1model(2); (true match { case true => 2; case false => (-1) }) })
  def f2(x: Int, y: Int): Int = 2
  def f3(x: Int, y: Int): Int = ((0 != { val v909: Int = 3; 2 }) match { case true => h2impl((3 / 1), (false match { case true => 3; case false => (-2) })); case false => h2impl((false match { case true => 3; case false => 2 }), 2) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (H1[0] match { case 0 => (-2); case 1 => H1[0] })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(Tuple1[X] match { case Tuple1[v345] => 7 }), (Tuple1[H1[2]] match { case Tuple1[v245] => ((v245 == v245) match { case true => (true match { case true => 2; case false => (-1) }) }) })]
  type F2[X <: Int, Y <: Int] = 2
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (0 != (Tuple1[3] match { case Tuple1[v909] => ((v909 == v909) match { case true => 2 }) })) match { case true => H2[SafeDiv[3, 1], (false match { case true => 3; case false => (-2) })]; case false => H2[(false match { case true => 3; case false => 2 }), 2] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[3, (-2)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 11]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 11]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 11]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 11]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 11]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 11]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 11]
