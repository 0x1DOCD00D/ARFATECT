package arfatect.gen.batch21

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2131:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((false || true) match { case true => { val v829: Int = 2; 3 }; case false => (7 match { case 0 => (-2); case 1 => (-1); case w506 => (-2) }) })) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = (((!false) match { case true => { val v298: Int = 7; 7 }; case false => h1model(3) }) / (x match { case 0 => { val v979: Int = (-2); 3 }; case 1 => { val v199: Int = 0; (-1) } }))
  def f3(x: Int, y: Int): Int = y

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((false || true) match { case true => (Tuple1[2] match { case Tuple1[v829] => ((v829 == v829) match { case true => 3 }) }); case false => (Tuple1[7] match { case Tuple1[0] => (-2); case Tuple1[1] => (-1); case Tuple1[w506] => (-2) }) })] }
  type F1[X <: Int, Y <: Int] = X
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(![false] match { case true => (Tuple1[7] match { case Tuple1[v298] => ((v298 == v298) match { case true => 7 }) }); case false => H1[3] }), (X match { case 0 => (Tuple1[(-2)] match { case Tuple1[v979] => ((v979 == v979) match { case true => 3 }) }); case 1 => (Tuple1[0] match { case Tuple1[v199] => ((v199 == v199) match { case true => (-1) }) }) })]
  type F3[X <: Int, Y <: Int] = Y
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Y
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 1]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
