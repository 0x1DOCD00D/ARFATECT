package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0304:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 3) })
  def f1(x: Int, y: Int): Int = (h1model({ val v803: Int = 0; 1 }) - { val v694: Int = h1model(3); x })
  def f2(x: Int, y: Int): Int = (f0({ val v31: Int = 1; 1 }, y) + 2)
  def f3(x: Int, y: Int): Int = ((f0(2, 3) <= 1) match { case true => 7; case false => h1model((true match { case true => 0; case false => (-2) })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 3] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (H1[(Tuple1[0] match { case Tuple1[v803] => ((v803 == v803) match { case true => 1 }) })] - (Tuple1[H1[3]] match { case Tuple1[v694] => ((v694 == v694) match { case true => X }) }))
  type F2[X <: Int, Y <: Int] = (F0[(Tuple1[1] match { case Tuple1[v31] => ((v31 == v31) match { case true => 1 }) }), Y] + 2)
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (F0[2, 3] <= 1) match { case true => 7; case false => H1[(true match { case true => 0; case false => (-2) })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-3)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-3)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-3)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-3)]
