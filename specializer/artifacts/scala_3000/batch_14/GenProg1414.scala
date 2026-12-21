package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1414:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h2impl(((-1) match { case 0 => 2; case 1 => 1; case w481 => 7 }), (true match { case true => 7; case false => 2 }))) })
  def f1(x: Int, y: Int): Int = (y - { val v230: Int = (0 - 2); 3 })
  def f2(x: Int, y: Int): Int = { val v916: Int = 2; ((false && false) match { case true => { val v592: Int = 2; 0 }; case false => y }) }
  def f3(x: Int, y: Int): Int = { val v708: Int = f0({ val v233: Int = 0; 0 }, x); ((false match { case true => (-2); case false => 2 }) match { case 0 => (1 % 7); case 1 => { val v934: Int = 0; 3 }; case w223 => (3 - 0) }) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), H2[(Tuple1[(-1)] match { case Tuple1[0] => 2; case Tuple1[1] => 1; case Tuple1[w481] => 7 }), (true match { case true => 7; case false => 2 })]] }
  type F1[X <: Int, Y <: Int] = (Y - (Tuple1[(0 - 2)] match { case Tuple1[v230] => ((v230 == v230) match { case true => 3 }) }))
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[2] match { case Tuple1[v916] => ((v916 == v916) match { case true => ((false && false) match { case true => (Tuple1[2] match { case Tuple1[v592] => ((v592 == v592) match { case true => 0 }) }); case false => Y }) }) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F0[H2, (Tuple1[0] match { case Tuple1[v233] => ((v233 == v233) match { case true => 0 }) }), X]] match { case Tuple1[v708] => ((v708 == v708) match { case true => (Tuple1[(false match { case true => (-2); case false => 2 })] match { case Tuple1[0] => SafeMod[1, 7]; case Tuple1[1] => (Tuple1[0] match { case Tuple1[v934] => ((v934 == v934) match { case true => 3 }) }); case Tuple1[w223] => (3 - 0) }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 3
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 3]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 3]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[4] =:= 3]
