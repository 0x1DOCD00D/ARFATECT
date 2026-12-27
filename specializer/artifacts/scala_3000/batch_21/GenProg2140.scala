package arfatect.gen.batch21

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2140:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (2 - a)) })
  def f1(x: Int, y: Int): Int = f0(x, { val v689: Int = 7; { val v142: Int = (-1); (-1) } })
  def f2(x: Int, y: Int): Int = { val v271: Int = f1(1, x); { val v702: Int = { val v270: Int = (-1); 0 }; { val v282: Int = (-1); 0 } } }
  def f3(x: Int, y: Int): Int = f0(y, (x match { case 0 => { val v2: Int = 0; 2 }; case 1 => x; case w255 => (false match { case true => 3; case false => 0 }) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (2 - A)] }
  type F1[X <: Int, Y <: Int] = F0[X, (Tuple1[7] match { case Tuple1[v689] => ((v689 == v689) match { case true => (Tuple1[(-1)] match { case Tuple1[v142] => ((v142 == v142) match { case true => (-1) }) }) }) })]
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[F1[1, X]] match { case Tuple1[v271] => ((v271 == v271) match { case true => (Tuple1[(Tuple1[(-1)] match { case Tuple1[v270] => ((v270 == v270) match { case true => 0 }) })] match { case Tuple1[v702] => (Tuple1[(-1)] match { case Tuple1[v282] => ((v282 == v282) match { case true => 0 }) }) }) }) }
  type F3[X <: Int, Y <: Int] = F0[Y, (Tuple1[X] match { case Tuple1[0] => (Tuple1[0] match { case Tuple1[v2] => ((v2 == v2) match { case true => 2 }) }); case Tuple1[1] => X; case Tuple1[w255] => (false match { case true => 3; case false => 0 }) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = (Y <= 0) match { case true => 0; case false => Resf0_0[(Y - 1)] }
  type Resf0_0[N <: Int] <: Int = (N <= 0) match { case true => 2; case false => Resf0_1[(N - 1)] }
  type Resf0_1[N <: Int] <: Int = (N <= 0) match { case true => 0; case false => Resf0_0[(N - 1)] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 2]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
