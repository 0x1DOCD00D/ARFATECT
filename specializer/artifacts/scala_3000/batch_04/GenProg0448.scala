package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0448:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = h2impl(x, { val v713: Int = (7 match { case 0 => 1; case 1 => 2; case w626 => 0 }); (0 + 2) })
  def f2(x: Int, y: Int): Int = f1(h1model((-2)), ((2 % 3) match { case 0 => ((-2) match { case 0 => 7; case 1 => (-2); case w621 => 3 }); case 1 => h2impl(3, (-2)); case w518 => (false match { case true => (-2); case false => 3 }) }))
  def f3(x: Int, y: Int): Int = (h2impl(y, (true match { case true => 3; case false => 0 })) match { case 0 => (y - (7 match { case 0 => 7; case 1 => 0; case w395 => (-1) })); case 1 => { val v992: Int = { val v192: Int = 3; 2 }; (3 match { case 0 => 0; case 1 => 0; case w750 => 0 }) } })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[X, (Tuple1[(Tuple1[7] match { case Tuple1[0] => 1; case Tuple1[1] => 2; case Tuple1[w626] => 0 })] match { case Tuple1[v713] => (0 + 2) })]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[H2, H1[(-2)], (Tuple1[SafeMod[2, 3]] match { case Tuple1[0] => (Tuple1[(-2)] match { case Tuple1[0] => 7; case Tuple1[1] => (-2); case Tuple1[w621] => 3 }); case Tuple1[1] => H2[3, (-2)]; case Tuple1[w518] => (false match { case true => (-2); case false => 3 }) })]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = H2[Y, (true match { case true => 3; case false => 0 })] match { case 0 => (Y - (Tuple1[7] match { case Tuple1[0] => 7; case Tuple1[1] => 0; case Tuple1[w395] => (-1) })); case 1 => (Tuple1[(Tuple1[3] match { case Tuple1[v192] => ((v192 == v192) match { case true => 2 }) })] match { case Tuple1[v992] => (Tuple1[3] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w750] => 0 }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = H2[Y, 3] match { case 0 => (Y - (-1)); case 1 => 0 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 2]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 2]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 2]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 2]
