package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0447:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((-1) * (0 match { case 0 => (-1); case 1 => 2; case w442 => (-2) }))) })
  def f1(x: Int, y: Int): Int = h1model({ val v623: Int = 1; (0 match { case 0 => 0; case 1 => (-1); case w574 => 1 }) })
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = ({ val v863: Int = { val v976: Int = 0; 0 }; 0 } match { case 0 => x; case 1 => (((-2) * 1) match { case 0 => (-1); case 1 => 7; case w987 => (-1) }); case w418 => ((2 * 3) match { case 0 => f2(3, 0); case 1 => { val v147: Int = (-2); 7 }; case w145 => f0((-2), 7) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((-1) * (Tuple1[0] match { case Tuple1[0] => (-1); case Tuple1[1] => 2; case Tuple1[w442] => (-2) }))] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(Tuple1[1] match { case Tuple1[v623] => ((v623 == v623) match { case true => (Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => (-1); case Tuple1[w574] => 1 }) }) })]
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(Tuple1[0] match { case Tuple1[v976] => ((v976 == v976) match { case true => 0 }) })] match { case Tuple1[v863] => 0 })] match { case Tuple1[0] => X; case Tuple1[1] => (Tuple1[((-2) * 1)] match { case Tuple1[0] => (-1); case Tuple1[1] => 7; case Tuple1[w987] => (-1) }); case Tuple1[w418] => (Tuple1[(2 * 3)] match { case Tuple1[0] => F2[3, 0]; case Tuple1[1] => (Tuple1[(-2)] match { case Tuple1[v147] => ((v147 == v147) match { case true => 7 }) }); case Tuple1[w145] => F0[(-2), 7] }) }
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
