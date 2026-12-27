package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1477:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((7 == 3) match { case true => { val v885: Int = (-1); 1 }; case false => { val v518: Int = (-1); 7 } })) })
  def f1(x: Int, y: Int): Int = f0(y, ((3 match { case 0 => 0; case 1 => 1 }) match { case 0 => ((-2) % 7); case 1 => f0(2, 0) }))
  def f2(x: Int, y: Int): Int = 0
  def f3(x: Int, y: Int): Int = { val v152: Int = 1; { val v38: Int = h1model(2); 7 } }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((7 == 3) match { case true => (Tuple1[(-1)] match { case Tuple1[v885] => ((v885 == v885) match { case true => 1 }) }); case false => (Tuple1[(-1)] match { case Tuple1[v518] => ((v518 == v518) match { case true => 7 }) }) })] }
  type F1[X <: Int, Y <: Int] = F0[Y, ((3 match { case 0 => 0; case 1 => 1 }) match { case 0 => SafeMod[(-2), 7]; case 1 => F0[2, 0] })]
  type F2[X <: Int, Y <: Int] = 0
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[1] match { case Tuple1[v152] => ((v152 == v152) match { case true => (Tuple1[H1[2]] match { case Tuple1[v38] => ((v38 == v38) match { case true => 7 }) }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[2]] match { case Tuple1[v38_1] => ((v38_1 == v38_1) match { case true => 7 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 7]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 7]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 7]
