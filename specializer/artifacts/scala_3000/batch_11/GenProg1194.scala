package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1194:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((2 / (-1)))) })
  def f1(x: Int, y: Int): Int = (x match { case 0 => (1 - x); case 1 => { val v115: Int = (-1); x }; case w415 => ((false match { case true => (-1); case false => 3 }) + { val v501: Int = 0; 2 }) })
  def f2(x: Int, y: Int): Int = (((3 <= 0) match { case true => y; case false => { val v677: Int = 0; 1 } }) match { case 0 => ((1 != 3) match { case true => ((-1) match { case 0 => 3; case 1 => (-1); case w171 => 0 }); case false => y }); case 1 => f1(f0((-1), (-1)), (1 - 0)); case w92 => h2impl((0 match { case 0 => 1; case 1 => (-2) }), (3 match { case 0 => 0; case 1 => 3; case w818 => 2 })) })
  def f3(x: Int, y: Int): Int = x

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[SafeDiv[2, (-1)]]] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[0] => (1 - X); case Tuple1[1] => (Tuple1[(-1)] match { case Tuple1[v115] => ((v115 == v115) match { case true => X }) }); case Tuple1[w415] => ((false match { case true => (-1); case false => 3 }) + (Tuple1[0] match { case Tuple1[v501] => ((v501 == v501) match { case true => 2 }) })) }
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((3 <= 0) match { case true => Y; case false => (Tuple1[0] match { case Tuple1[v677] => ((v677 == v677) match { case true => 1 }) }) })] match { case Tuple1[0] => ((1 != 3) match { case true => (Tuple1[(-1)] match { case Tuple1[0] => 3; case Tuple1[1] => (-1); case Tuple1[w171] => 0 }); case false => Y }); case Tuple1[1] => F1[F0[H1, (-1), (-1)], (1 - 0)]; case Tuple1[w92] => H2[(0 match { case 0 => 1; case 1 => (-2) }), (Tuple1[3] match { case Tuple1[0] => 0; case Tuple1[1] => 3; case Tuple1[w818] => 2 })] }
  type F3[X <: Int, Y <: Int] = X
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
