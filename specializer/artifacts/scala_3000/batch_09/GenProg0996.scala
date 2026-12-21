package arfatect.gen.batch09

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0996:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = (0 match { case 0 => h1model(0); case 1 => { val v510: Int = y; f0(2, (-2)) }; case w72 => y })
  def f2(x: Int, y: Int): Int = (((0 <= 7) match { case true => 2; case false => h1model(7) }) match { case 0 => { val v870: Int = (1 - 1); 3 }; case 1 => y; case w719 => h2impl((false match { case true => 0; case false => 2 }), (0 match { case 0 => 7; case 1 => (-2) })) })
  def f3(x: Int, y: Int): Int = { val v354: Int = 2; x }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[0] match { case Tuple1[0] => H1[0]; case Tuple1[1] => (Tuple1[Y] match { case Tuple1[v510] => F0[2, (-2)] }); case Tuple1[w72] => Y }
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((0 <= 7) match { case true => 2; case false => H1[7] })] match { case Tuple1[0] => (Tuple1[(1 - 1)] match { case Tuple1[v870] => ((v870 == v870) match { case true => 3 }) }); case Tuple1[1] => Y; case Tuple1[w719] => H2[(false match { case true => 0; case false => 2 }), (0 match { case 0 => 7; case 1 => (-2) })] }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[2] match { case Tuple1[v354] => ((v354 == v354) match { case true => X }) }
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
