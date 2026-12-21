package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0167:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = 0
  def f2(x: Int, y: Int): Int = (h1model({ val v844: Int = 3; 0 }) match { case 0 => x; case 1 => ((0 match { case 0 => 3; case 1 => (-2) }) / f1(0, 1)); case w734 => f1(((-2) match { case 0 => 2; case 1 => 2 }), { val v62: Int = (-2); 7 }) })
  def f3(x: Int, y: Int): Int = (((true match { case true => (-1); case false => (-1) }) <= 3) match { case true => h2impl(7, x); case false => ((7 match { case 0 => 2; case 1 => 2; case w859 => 1 }) match { case 0 => f2((-2), 3); case 1 => y; case w514 => ((-1) % 0) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] = 0
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[(Tuple1[3] match { case Tuple1[v844] => ((v844 == v844) match { case true => 0 }) })]] match { case Tuple1[0] => X; case Tuple1[1] => SafeDiv[(0 match { case 0 => 3; case 1 => (-2) }), F1[0, 1]]; case Tuple1[w734] => F1[((-2) match { case 0 => 2; case 1 => 2 }), (Tuple1[(-2)] match { case Tuple1[v62] => ((v62 == v62) match { case true => 7 }) })] }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((true match { case true => (-1); case false => (-1) }) <= 3) match { case true => H2[7, X]; case false => (Tuple1[(Tuple1[7] match { case Tuple1[0] => 2; case Tuple1[1] => 2; case Tuple1[w859] => 1 })] match { case Tuple1[0] => F2[H1, (-2), 3]; case Tuple1[1] => Y; case Tuple1[w514] => SafeMod[(-1), 0] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[7, 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 22]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 21]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 19]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 19]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 19]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 19]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 19]
