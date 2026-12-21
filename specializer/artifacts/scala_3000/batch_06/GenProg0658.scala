package arfatect.gen.batch06

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0658:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 / (-2)) match { case 0 => ((-1) % (-2)); case 1 => 0 })) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = (({ val v325: Int = 1; (-1) } != 2) match { case true => (y % (true match { case true => (-2); case false => 2 })); case false => ({ val v790: Int = (-1); (-1) } + x) })
  def f3(x: Int, y: Int): Int = f1({ val v903: Int = (1 + 0); 2 }, ((true match { case true => 1; case false => 1 }) / x))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (SafeDiv[0, (-2)] match { case 0 => SafeMod[(-1), (-2)]; case 1 => 0 })] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] <: Int = ((Tuple1[1] match { case Tuple1[v325] => ((v325 == v325) match { case true => (-1) }) }) != 2) match { case true => SafeMod[Y, (true match { case true => (-2); case false => 2 })]; case false => ((Tuple1[(-1)] match { case Tuple1[v790] => ((v790 == v790) match { case true => (-1) }) }) + X) }
  type F3[X <: Int, Y <: Int] = F1[(Tuple1[(1 + 0)] match { case Tuple1[v903] => ((v903 == v903) match { case true => 2 }) }), SafeDiv[(true match { case true => 1; case false => 1 }), X]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck2 = summon[F3[2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
