package arfatect.gen.batch20

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2086:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h2impl(h2impl(7, 2), h1model(2))) })
  def f1(x: Int, y: Int): Int = h1model(y)
  def f2(x: Int, y: Int): Int = (y match { case 0 => (h1model((-2)) match { case 0 => 0; case 1 => { val v913: Int = 0; 2 }; case w759 => y }); case 1 => ((2 match { case 0 => 3; case 1 => 1; case w480 => (-1) }) % { val v43: Int = (-2); 2 }); case w160 => (h1model((-1)) * f0(7, (-1))) })
  def f3(x: Int, y: Int): Int = h2impl((((-2) <= 3) match { case true => (0 * 7); case false => 1 }), { val v639: Int = (0 match { case 0 => 0; case 1 => 3 }); { val v622: Int = (-2); 1 } })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, H2, (N - 1), H2[H2[7, 2], H1[2]]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[Y]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => (Tuple1[H1[(-2)]] match { case Tuple1[0] => 0; case Tuple1[1] => (Tuple1[0] match { case Tuple1[v913] => ((v913 == v913) match { case true => 2 }) }); case Tuple1[w759] => Y }); case Tuple1[1] => SafeMod[(Tuple1[2] match { case Tuple1[0] => 3; case Tuple1[1] => 1; case Tuple1[w480] => (-1) }), (Tuple1[(-2)] match { case Tuple1[v43] => ((v43 == v43) match { case true => 2 }) })]; case Tuple1[w160] => (H1[(-1)] * F0[H1, H2, 7, (-1)]) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(((-2) <= 3) match { case true => (0 * 7); case false => 1 }), (Tuple1[(0 match { case 0 => 0; case 1 => 3 })] match { case Tuple1[v639] => (Tuple1[(-2)] match { case Tuple1[v622] => ((v622 == v622) match { case true => 1 }) }) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[0, 1]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-1)]
