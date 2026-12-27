package arfatect.gen.batch27

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2759:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((2 <= 2) match { case true => { val v480: Int = (-2); (-1) }; case false => a })) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = (((!false) match { case true => h1model(1); case false => x }) * (x match { case 0 => y; case 1 => (-2) }))
  def f3(x: Int, y: Int): Int = { val v526: Int = ((0 != 1) match { case true => h1model(0); case false => { val v470: Int = 0; 1 } }); y }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((2 <= 2) match { case true => (Tuple1[(-2)] match { case Tuple1[v480] => ((v480 == v480) match { case true => (-1) }) }); case false => A })] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((![false] match { case true => H1[1]; case false => X }) * (X match { case 0 => Y; case 1 => (-2) }))
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((0 != 1) match { case true => H1[0]; case false => (Tuple1[0] match { case Tuple1[v470] => ((v470 == v470) match { case true => 1 }) }) })] match { case Tuple1[v526] => Y }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[0]] match { case Tuple1[v526_1] => ((v526_1 == v526_1) match { case true => Y }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 4]
