package arfatect.gen.batch18

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1815:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model(3) match { case 0 => (3 - (-1)); case 1 => n; case w570 => { val v544: Int = 3; 7 } })) })
  def f1(x: Int, y: Int): Int = ((y == ((-2) match { case 0 => (-1); case 1 => 1 })) match { case true => h2impl((2 match { case 0 => (-2); case 1 => 3; case w858 => 3 }), (7 / 2)); case false => 0 })
  def f2(x: Int, y: Int): Int = { val v112: Int = ((0 + (-2)) match { case 0 => (true match { case true => 0; case false => (-1) }); case 1 => y }); y }
  def f3(x: Int, y: Int): Int = h2impl((7 match { case 0 => ((-1) match { case 0 => (-1); case 1 => 0 }); case 1 => (-2); case w412 => (false match { case true => 3; case false => 7 }) }), { val v924: Int = x; v924 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[H1[3]] match { case Tuple1[0] => (3 - (-1)); case Tuple1[1] => N; case Tuple1[w570] => (Tuple1[3] match { case Tuple1[v544] => ((v544 == v544) match { case true => 7 }) }) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (Y == ((-2) match { case 0 => (-1); case 1 => 1 })) match { case true => H2[(Tuple1[2] match { case Tuple1[0] => (-2); case Tuple1[1] => 3; case Tuple1[w858] => 3 }), SafeDiv[7, 2]]; case false => 0 }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[((0 + (-2)) match { case 0 => (true match { case true => 0; case false => (-1) }); case 1 => Y })] match { case Tuple1[v112] => Y }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(Tuple1[7] match { case Tuple1[0] => ((-1) match { case 0 => (-1); case 1 => 0 }); case Tuple1[1] => (-2); case Tuple1[w412] => (false match { case true => 3; case false => 7 }) }), (Tuple1[X] match { case Tuple1[v924] => v924 })]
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
