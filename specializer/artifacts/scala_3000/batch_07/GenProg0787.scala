package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0787:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-2) <= 3) match { case true => (7 + 0); case false => (true match { case true => 3; case false => 2 }) })) })
  def f1(x: Int, y: Int): Int = (y match { case 0 => ((3 < (-2)) match { case true => (true match { case true => (-1); case false => 2 }); case false => x }); case 1 => ((!true) match { case true => h2impl(7, 7); case false => { val v164: Int = (-1); 0 } }) })
  def f2(x: Int, y: Int): Int = { val v427: Int = 0; ((false && true) match { case true => 2; case false => (-1) }) }
  def f3(x: Int, y: Int): Int = (((7 <= 0) || (0 < (-1))) match { case true => 0; case false => ((false && false) match { case true => { val v250: Int = 0; 3 }; case false => y }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (((-2) <= 3) match { case true => (7 + 0); case false => (true match { case true => 3; case false => 2 }) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Y match { case 0 => ((3 < (-2)) match { case true => (true match { case true => (-1); case false => 2 }); case false => X }); case 1 => (![true] match { case true => H2[7, 7]; case false => (Tuple1[(-1)] match { case Tuple1[v164] => ((v164 == v164) match { case true => 0 }) }) }) }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[0] match { case Tuple1[v427] => ((v427 == v427) match { case true => ((false && true) match { case true => 2; case false => (-1) }) }) }
  type F3[X <: Int, Y <: Int] <: Int = ((7 <= 0) || (0 < (-1))) match { case true => 0; case false => ((false && false) match { case true => (Tuple1[0] match { case Tuple1[v250] => ((v250 == v250) match { case true => 3 }) }); case false => Y }) }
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
