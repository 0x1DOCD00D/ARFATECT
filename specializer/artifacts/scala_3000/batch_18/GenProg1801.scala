package arfatect.gen.batch18

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1801:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((true && true) match { case true => (0 + (-2)); case false => a })) })
  def f1(x: Int, y: Int): Int = ({ val v862: Int = h1model(0); ((-1) % 3) } match { case 0 => (((-2) == 2) match { case true => (2 % 0); case false => f0(2, 2) }); case 1 => ((0 != (-2)) match { case true => h1model(7); case false => (true match { case true => 7; case false => 0 }) }); case w815 => (y match { case 0 => (2 % 3); case 1 => 0 }) })
  def f2(x: Int, y: Int): Int = f0(f0(y, x), 3)
  def f3(x: Int, y: Int): Int = x

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((true && true) match { case true => (0 + (-2)); case false => A })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H1[0]] match { case Tuple1[v862] => ((v862 == v862) match { case true => SafeMod[(-1), 3] }) })] match { case Tuple1[0] => (((-2) == 2) match { case true => SafeMod[2, 0]; case false => F0[2, 2] }); case Tuple1[1] => ((0 != (-2)) match { case true => H1[7]; case false => (true match { case true => 7; case false => 0 }) }); case Tuple1[w815] => (Y match { case 0 => SafeMod[2, 3]; case 1 => 0 }) }
  type F2[X <: Int, Y <: Int] = F0[F0[Y, X], 3]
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
