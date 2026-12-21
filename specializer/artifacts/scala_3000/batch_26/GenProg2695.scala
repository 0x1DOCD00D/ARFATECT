package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2695:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v714: Int = n; n }) })
  def f1(x: Int, y: Int): Int = { val v146: Int = (7 + (3 % (-1))); 0 }
  def f2(x: Int, y: Int): Int = ((((-1) == 3) || ((-1) == 7)) match { case true => ((0 match { case 0 => 2; case 1 => 3; case w960 => (-2) }) + f0(0, (-2))); case false => ((3 - 1) match { case 0 => x; case 1 => f0(0, (-1)); case w953 => (false match { case true => 2; case false => 1 }) }) })
  def f3(x: Int, y: Int): Int = 0

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[N] match { case Tuple1[v714] => N })] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[(7 + SafeMod[3, (-1)])] match { case Tuple1[v146] => ((v146 == v146) match { case true => 0 }) }
  type F2[X <: Int, Y <: Int] <: Int = (((-1) == 3) || ((-1) == 7)) match { case true => ((Tuple1[0] match { case Tuple1[0] => 2; case Tuple1[1] => 3; case Tuple1[w960] => (-2) }) + F0[0, (-2)]); case false => (Tuple1[(3 - 1)] match { case Tuple1[0] => X; case Tuple1[1] => F0[0, (-1)]; case Tuple1[w953] => (false match { case true => 2; case false => 1 }) }) }
  type F3[X <: Int, Y <: Int] = 0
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
