package arfatect.gen.batch21

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2136:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-2) - (-1)) match { case 0 => n; case 1 => (1 match { case 0 => 0; case 1 => 3; case w418 => 1 }); case w557 => ((-2) match { case 0 => 2; case 1 => 1; case w359 => 0 }) })) })
  def f1(x: Int, y: Int): Int = (((true && true) && (0 == 2)) match { case true => ({ val v669: Int = 3; 1 } % x); case false => (0 / (0 % (-2))) })
  def f2(x: Int, y: Int): Int = h1model(({ val v143: Int = 1; 7 } match { case 0 => ((-2) + 0); case 1 => (1 - 7); case w722 => x }))
  def f3(x: Int, y: Int): Int = { val v359: Int = (x + 7); (x * x) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[((-2) - (-1))] match { case Tuple1[0] => N; case Tuple1[1] => (Tuple1[1] match { case Tuple1[0] => 0; case Tuple1[1] => 3; case Tuple1[w418] => 1 }); case Tuple1[w557] => (Tuple1[(-2)] match { case Tuple1[0] => 2; case Tuple1[1] => 1; case Tuple1[w359] => 0 }) })] }
  type F1[X <: Int, Y <: Int] <: Int = ((true && true) && (0 == 2)) match { case true => SafeMod[(Tuple1[3] match { case Tuple1[v669] => ((v669 == v669) match { case true => 1 }) }), X]; case false => SafeDiv[0, SafeMod[0, (-2)]] }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(Tuple1[(Tuple1[1] match { case Tuple1[v143] => ((v143 == v143) match { case true => 7 }) })] match { case Tuple1[0] => ((-2) + 0); case Tuple1[1] => (1 - 7); case Tuple1[w722] => X })]
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[(X + 7)] match { case Tuple1[v359] => ((v359 == v359) match { case true => (X * X) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 4
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 4]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 4]
  val rtloCheck1 = summon[Resf3_0[0] =:= 4]
  val rtloCheck2 = summon[Resf3_0[1] =:= 4]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
