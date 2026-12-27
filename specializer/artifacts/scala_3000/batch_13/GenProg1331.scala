package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1331:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((3 == 0) match { case true => h1model(7); case false => (1 * 1) })) })
  def f1(x: Int, y: Int): Int = (y match { case 0 => 0; case 1 => 3 })
  def f2(x: Int, y: Int): Int = f1(((0 / (-1)) match { case 0 => { val v686: Int = 2; 1 }; case 1 => (true match { case true => 3; case false => 0 }); case w809 => { val v59: Int = (-2); (-1) } }), (1 / h2impl((-1), 0)))
  def f3(x: Int, y: Int): Int = ((h2impl(0, 3) match { case 0 => (false match { case true => 1; case false => (-2) }); case 1 => x; case w823 => (false match { case true => 1; case false => (-1) }) }) / x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), ((3 == 0) match { case true => H1[7]; case false => (1 * 1) })] }
  type F1[X <: Int, Y <: Int] <: Int = Y match { case 0 => 0; case 1 => 3 }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[(Tuple1[SafeDiv[0, (-1)]] match { case Tuple1[0] => (Tuple1[2] match { case Tuple1[v686] => ((v686 == v686) match { case true => 1 }) }); case Tuple1[1] => (true match { case true => 3; case false => 0 }); case Tuple1[w809] => (Tuple1[(-2)] match { case Tuple1[v59] => ((v59 == v59) match { case true => (-1) }) }) }), SafeDiv[1, H2[(-1), 0]]]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(Tuple1[H2[0, 3]] match { case Tuple1[0] => (false match { case true => 1; case false => (-2) }); case Tuple1[1] => X; case Tuple1[w823] => (false match { case true => 1; case false => (-1) }) }), X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = SafeDiv[(Tuple1[H2[0, 3]] match { case Tuple1[0] => (-2); case Tuple1[1] => 2; case Tuple1[w823_1] => (-1) }), 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 1]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 0]
