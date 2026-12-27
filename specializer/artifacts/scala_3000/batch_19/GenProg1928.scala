package arfatect.gen.batch19

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1928:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(h2impl(7, 0))) })
  def f1(x: Int, y: Int): Int = f0((y match { case 0 => (0 % 0); case 1 => y; case w657 => w657 }), ((0 < (-2)) match { case true => h1model(0); case false => y }))
  def f2(x: Int, y: Int): Int = { val v178: Int = h1model({ val v725: Int = (-2); 3 }); (f1(3, 7) / h2impl((-2), 0)) }
  def f3(x: Int, y: Int): Int = ((!(7 == 3)) match { case true => f2(y, x); case false => 1 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, H2, (N - 1), H1[H2[7, 0]]] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, H2, (Tuple1[Y] match { case Tuple1[0] => SafeMod[0, 0]; case Tuple1[1] => Y; case Tuple1[w657] => w657 }), ((0 < (-2)) match { case true => H1[0]; case false => Y })]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[(Tuple1[(-2)] match { case Tuple1[v725] => ((v725 == v725) match { case true => 3 }) })]] match { case Tuple1[v178] => ((v178 == v178) match { case true => SafeDiv[F1[H1, H2, 3, 7], H2[(-2), 0]] }) }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![(7 == 3)] match { case true => F2[H1, H2, Y, X]; case false => 1 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[3]] match { case Tuple1[v178_1] => ((v178_1 == v178_1) match { case true => SafeDiv[(Tuple1[H1[H2[7, 0]]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => (Tuple1[H1[H2[7, 0]]] match { case Tuple1[a_3] => ((a_3 == a_3) match { case true => (Tuple1[H1[H2[7, 0]]] match { case Tuple1[a_4] => ((a_4 == a_4) match { case true => (Tuple1[H1[H2[7, 0]]] match { case Tuple1[a_5] => ((a_5 == a_5) match { case true => (Tuple1[H1[H2[7, 0]]] match { case Tuple1[a_6] => ((a_6 == a_6) match { case true => (Tuple1[H1[H2[7, 0]]] match { case Tuple1[a_7] => ((a_7 == a_7) match { case true => (Tuple1[H1[H2[7, 0]]] match { case Tuple1[a_8] => ((a_8 == a_8) match { case true => a_8 }) }) }) }) }) }) }) }) }) }) }) }) }) }), H2[(-2), 0]] }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
