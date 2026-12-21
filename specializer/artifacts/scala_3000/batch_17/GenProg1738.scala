package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1738:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a match { case 0 => 7; case 1 => 2; case w382 => w382 })) })
  def f1(x: Int, y: Int): Int = ((x != (1 * (-2))) match { case true => (-1); case false => { val v806: Int = { val v696: Int = 3; 0 }; 0 } })
  def f2(x: Int, y: Int): Int = ((x % h2impl(3, 3)) match { case 0 => (((-1) == 0) match { case true => f1((-2), (-1)); case false => { val v843: Int = 0; 7 } }); case 1 => (((-2) * 7) match { case 0 => ((-1) % 3); case 1 => f0(3, 0) }) })
  def f3(x: Int, y: Int): Int = 1

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[A] match { case Tuple1[0] => 7; case Tuple1[1] => 2; case Tuple1[w382] => w382 })] }
  type F1[X <: Int, Y <: Int] <: Int = (X != (1 * (-2))) match { case true => (-1); case false => (Tuple1[(Tuple1[3] match { case Tuple1[v696] => ((v696 == v696) match { case true => 0 }) })] match { case Tuple1[v806] => 0 }) }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = SafeMod[X, H2[3, 3]] match { case 0 => (((-1) == 0) match { case true => F1[(-2), (-1)]; case false => (Tuple1[0] match { case Tuple1[v843] => ((v843 == v843) match { case true => 7 }) }) }); case 1 => (((-2) * 7) match { case 0 => SafeMod[(-1), 3]; case 1 => F0[3, 0] }) }
  type F3[X <: Int, Y <: Int] = 1
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 1
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 1]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 1]
