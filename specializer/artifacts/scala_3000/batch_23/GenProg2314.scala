package arfatect.gen.batch23

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2314:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (n match { case 0 => (-2); case 1 => a })) })
  def f1(x: Int, y: Int): Int = ({ val v36: Int = x; f0((-1), (-1)) } - h1model({ val v859: Int = 1; 7 }))
  def f2(x: Int, y: Int): Int = 0
  def f3(x: Int, y: Int): Int = ((!(1 != 1)) match { case true => x; case false => ((0 match { case 0 => 3; case 1 => (-1); case w909 => 1 }) - { val v83: Int = 1; 0 }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (N match { case 0 => (-2); case 1 => A })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[X] match { case Tuple1[v36] => F0[(-1), (-1)] }) - H1[(Tuple1[1] match { case Tuple1[v859] => ((v859 == v859) match { case true => 7 }) })])
  type F2[X <: Int, Y <: Int] = 0
  type F3[X <: Int, Y <: Int] <: Int = ![(1 != 1)] match { case true => X; case false => ((Tuple1[0] match { case Tuple1[0] => 3; case Tuple1[1] => (-1); case Tuple1[w909] => 1 }) - (Tuple1[1] match { case Tuple1[v83] => ((v83 == v83) match { case true => 0 }) })) }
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
