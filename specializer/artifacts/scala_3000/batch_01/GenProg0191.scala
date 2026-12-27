package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0191:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v724: Int = 1; 3 }) })
  def f1(x: Int, y: Int): Int = (h2impl({ val v671: Int = 2; 2 }, y) + (((-1) / 0) match { case 0 => f0((-1), 7); case 1 => (3 / 7) }))
  def f2(x: Int, y: Int): Int = f1(((!false) match { case true => (false match { case true => 3; case false => 0 }); case false => (false match { case true => 2; case false => 2 }) }), f1(y, x))
  def f3(x: Int, y: Int): Int = (f0(h1model(0), (2 match { case 0 => 7; case 1 => 2; case w783 => 2 })) match { case 0 => (y match { case 0 => (7 match { case 0 => (-2); case 1 => 7; case w150 => 0 }); case 1 => { val v786: Int = (-1); (-2) } }); case 1 => y; case w791 => (((-2) match { case 0 => (-1); case 1 => 2; case w808 => 7 }) match { case 0 => y; case 1 => x; case w650 => 1 }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[1] match { case Tuple1[v724] => ((v724 == v724) match { case true => 3 }) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (H2[(Tuple1[2] match { case Tuple1[v671] => ((v671 == v671) match { case true => 2 }) }), Y] + (SafeDiv[(-1), 0] match { case 0 => F0[(-1), 7]; case 1 => SafeDiv[3, 7] }))
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[H2, (![false] match { case true => (false match { case true => 3; case false => 0 }); case false => (false match { case true => 2; case false => 2 }) }), F1[H2, Y, X]]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F0[H1[0], (Tuple1[2] match { case Tuple1[0] => 7; case Tuple1[1] => 2; case Tuple1[w783] => 2 })]] match { case Tuple1[0] => (Y match { case 0 => (Tuple1[7] match { case Tuple1[0] => (-2); case Tuple1[1] => 7; case Tuple1[w150] => 0 }); case 1 => (Tuple1[(-1)] match { case Tuple1[v786] => ((v786 == v786) match { case true => (-2) }) }) }); case Tuple1[1] => Y; case Tuple1[w791] => (Tuple1[(Tuple1[(-2)] match { case Tuple1[0] => (-1); case Tuple1[1] => 2; case Tuple1[w808] => 7 })] match { case Tuple1[0] => Y; case Tuple1[1] => X; case Tuple1[w650] => 1 }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H1[0]] match { case Tuple1[n_1] => ((n_1 == n_1) match { case true => ((n_1 <= 0) match { case true => 2; case false => Resf0_0[(n_1 - 1)] }) }) })] match { case Tuple1[0] => (Y match { case 0 => 0; case 1 => (-2) }); case Tuple1[1] => Y; case Tuple1[w791_2] => 1 }
  type Resf0_0[N <: Int] <: Int = (N <= 0) match { case true => 3; case false => Resf0_0[(N - 1)] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 1]
