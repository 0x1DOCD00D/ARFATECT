package arfatect.gen.batch19

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1958:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 0) })
  def f1(x: Int, y: Int): Int = (({ val v349: Int = (-2); 0 } < { val v659: Int = (-1); 0 }) match { case true => ((7 == 0) match { case true => (0 / 1); case false => { val v40: Int = 1; 0 } }); case false => { val v709: Int = (7 match { case 0 => 1; case 1 => (-2); case w972 => 0 }); 3 } })
  def f2(x: Int, y: Int): Int = 0
  def f3(x: Int, y: Int): Int = h2impl({ val v175: Int = { val v104: Int = 0; 0 }; (7 + 0) }, x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 0] }
  type F1[X <: Int, Y <: Int] <: Int = ((Tuple1[(-2)] match { case Tuple1[v349] => ((v349 == v349) match { case true => 0 }) }) < (Tuple1[(-1)] match { case Tuple1[v659] => ((v659 == v659) match { case true => 0 }) })) match { case true => ((7 == 0) match { case true => SafeDiv[0, 1]; case false => (Tuple1[1] match { case Tuple1[v40] => ((v40 == v40) match { case true => 0 }) }) }); case false => (Tuple1[(Tuple1[7] match { case Tuple1[0] => 1; case Tuple1[1] => (-2); case Tuple1[w972] => 0 })] match { case Tuple1[v709] => 3 }) }
  type F2[X <: Int, Y <: Int] = 0
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(Tuple1[(Tuple1[0] match { case Tuple1[v104] => ((v104 == v104) match { case true => 0 }) })] match { case Tuple1[v175] => (7 + 0) }), X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[7, 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 22]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 21]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 19]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 19]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 19]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 19]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 19]
