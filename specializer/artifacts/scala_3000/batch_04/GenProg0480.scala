package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0480:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (7 match { case 0 => { val v466: Int = 1; 3 }; case 1 => { val v92: Int = 0; 0 } })) })
  def f1(x: Int, y: Int): Int = ({ val v737: Int = 1; h1model(7) } - ((!false) match { case true => f0(0, (-2)); case false => y }))
  def f2(x: Int, y: Int): Int = h2impl(0, y)
  def f3(x: Int, y: Int): Int = h2impl(({ val v802: Int = 0; 0 } match { case 0 => (true match { case true => 2; case false => 0 }); case 1 => ((-2) match { case 0 => (-2); case 1 => 2; case w70 => 7 }) }), ({ val v398: Int = 7; 2 } match { case 0 => (0 * 2); case 1 => (7 + 0); case w975 => w975 }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (7 match { case 0 => (Tuple1[1] match { case Tuple1[v466] => ((v466 == v466) match { case true => 3 }) }); case 1 => (Tuple1[0] match { case Tuple1[v92] => ((v92 == v92) match { case true => 0 }) }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[1] match { case Tuple1[v737] => ((v737 == v737) match { case true => H1[7] }) }) - (![false] match { case true => F0[0, (-2)]; case false => Y }))
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[0, Y]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[((Tuple1[0] match { case Tuple1[v802] => ((v802 == v802) match { case true => 0 }) }) match { case 0 => (true match { case true => 2; case false => 0 }); case 1 => (Tuple1[(-2)] match { case Tuple1[0] => (-2); case Tuple1[1] => 2; case Tuple1[w70] => 7 }) }), (Tuple1[(Tuple1[7] match { case Tuple1[v398] => ((v398 == v398) match { case true => 2 }) })] match { case Tuple1[0] => (0 * 2); case Tuple1[1] => (7 + 0); case Tuple1[w975] => w975 })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[2, 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 4]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 4]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 4]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 4]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 4]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 4]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 4]
