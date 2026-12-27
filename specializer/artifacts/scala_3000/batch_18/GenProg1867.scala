package arfatect.gen.batch18

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1867:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(1)) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = ((!(false || false)) match { case true => ({ val v723: Int = (-1); 0 } - h2impl(0, 3)); case false => y })
  def f3(x: Int, y: Int): Int = (((7 match { case 0 => 1; case 1 => 7; case w868 => 3 }) < y) match { case true => (h2impl(0, 0) match { case 0 => { val v156: Int = (-1); 7 }; case 1 => f0(3, 3); case w414 => h1model(0) }); case false => y })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[1]] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![(false || false)] match { case true => ((Tuple1[(-1)] match { case Tuple1[v723] => ((v723 == v723) match { case true => 0 }) }) - H2[0, 3]); case false => Y }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((Tuple1[7] match { case Tuple1[0] => 1; case Tuple1[1] => 7; case Tuple1[w868] => 3 }) < Y) match { case true => (Tuple1[H2[0, 0]] match { case Tuple1[0] => (Tuple1[(-1)] match { case Tuple1[v156] => ((v156 == v156) match { case true => 7 }) }); case Tuple1[1] => F0[H1, 3, 3]; case Tuple1[w414] => H1[0] }); case false => Y }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = (3 < Y) match { case true => (Tuple1[H2[0, 0]] match { case Tuple1[0] => 7; case Tuple1[1] => (Tuple1[H1[1]] match { case Tuple1[a_c9] => ((a_c9 == a_c9) match { case true => (Tuple1[H1[1]] match { case Tuple1[a_c10] => ((a_c10 == a_c10) match { case true => (Tuple1[H1[1]] match { case Tuple1[a_c11] => ((a_c11 == a_c11) match { case true => a_c11 }) }) }) }) }) }); case Tuple1[w414_1] => H1[0] }); case false => Y }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= 7]
