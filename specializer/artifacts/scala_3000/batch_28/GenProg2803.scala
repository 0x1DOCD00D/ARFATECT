package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2803:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((!false) match { case true => h1model(2); case false => (1 match { case 0 => 0; case 1 => (-2); case w817 => 3 }) })) })
  def f1(x: Int, y: Int): Int = f0((f0(3, 0) match { case 0 => y; case 1 => 0; case w334 => w334 }), h2impl((7 match { case 0 => (-2); case 1 => 0; case w922 => 0 }), y))
  def f2(x: Int, y: Int): Int = { val v560: Int = (f0(3, 0) match { case 0 => (3 - 2); case 1 => { val v962: Int = 1; 0 } }); ((!true) match { case true => y; case false => { val v161: Int = (-2); (-2) } }) }
  def f3(x: Int, y: Int): Int = 7

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (![false] match { case true => H1[2]; case false => (Tuple1[1] match { case Tuple1[0] => 0; case Tuple1[1] => (-2); case Tuple1[w817] => 3 }) })] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, (Tuple1[F0[H1, 3, 0]] match { case Tuple1[0] => Y; case Tuple1[1] => 0; case Tuple1[w334] => w334 }), H2[(Tuple1[7] match { case Tuple1[0] => (-2); case Tuple1[1] => 0; case Tuple1[w922] => 0 }), Y]]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(F0[H1, 3, 0] match { case 0 => (3 - 2); case 1 => (Tuple1[1] match { case Tuple1[v962] => ((v962 == v962) match { case true => 0 }) }) })] match { case Tuple1[v560] => (![true] match { case true => Y; case false => (Tuple1[(-2)] match { case Tuple1[v161] => ((v161 == v161) match { case true => (-2) }) }) }) }
  type F3[X <: Int, Y <: Int] = 7
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 7
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 7]
  val closedCheck1 = summon[F3[0, 1] =:= 7]
  val closedCheck2 = summon[F3[2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[4] =:= 7]
