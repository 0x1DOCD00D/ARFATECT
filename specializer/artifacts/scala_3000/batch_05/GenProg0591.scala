package arfatect.gen.batch05

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0591:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(h2impl(3, 0))) })
  def f1(x: Int, y: Int): Int = (((0 <= 2) match { case true => (-2); case false => { val v684: Int = 2; 1 } }) / { val v245: Int = (false match { case true => 0; case false => 7 }); 1 })
  def f2(x: Int, y: Int): Int = ((!(0 != 2)) match { case true => (f0(2, 3) match { case 0 => (3 match { case 0 => 0; case 1 => 0; case w797 => 0 }); case 1 => (false match { case true => (-2); case false => 0 }); case w501 => ((-1) * (-1)) }); case false => ((false && true) match { case true => ((-2) / 0); case false => f0(7, 3) }) })
  def f3(x: Int, y: Int): Int = (x % (f2(0, 1) match { case 0 => 1; case 1 => (1 match { case 0 => 7; case 1 => (-2) }); case w276 => (0 match { case 0 => (-1); case 1 => 0; case w947 => (-1) }) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, H2, (N - 1), H1[H2[3, 0]]] }
  type F1[X <: Int, Y <: Int] = SafeDiv[((0 <= 2) match { case true => (-2); case false => (Tuple1[2] match { case Tuple1[v684] => ((v684 == v684) match { case true => 1 }) }) }), (Tuple1[(false match { case true => 0; case false => 7 })] match { case Tuple1[v245] => 1 })]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![(0 != 2)] match { case true => (Tuple1[F0[H1, H2, 2, 3]] match { case Tuple1[0] => (Tuple1[3] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w797] => 0 }); case Tuple1[1] => (false match { case true => (-2); case false => 0 }); case Tuple1[w501] => ((-1) * (-1)) }); case false => ((false && true) match { case true => SafeDiv[(-2), 0]; case false => F0[H1, H2, 7, 3] }) }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[X, (Tuple1[F2[H1, H2, 0, 1]] match { case Tuple1[0] => 1; case Tuple1[1] => (1 match { case 0 => 7; case 1 => (-2) }); case Tuple1[w276] => (Tuple1[0] match { case Tuple1[0] => (-1); case Tuple1[1] => 0; case Tuple1[w947] => (-1) }) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = SafeMod[2, (Tuple1[(Tuple1[H1[H2[3, 0]]] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => (Tuple1[H1[H2[3, 0]]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => (Tuple1[H1[H2[3, 0]]] match { case Tuple1[a_3] => ((a_3 == a_3) match { case true => (Tuple1[H1[H2[3, 0]]] match { case Tuple1[a_4] => ((a_4 == a_4) match { case true => (Tuple1[H1[H2[3, 0]]] match { case Tuple1[a_5] => ((a_5 == a_5) match { case true => (Tuple1[H1[H2[3, 0]]] match { case Tuple1[a_6] => ((a_6 == a_6) match { case true => (Tuple1[H1[H2[3, 0]]] match { case Tuple1[a_7] => ((a_7 == a_7) match { case true => a_7 }) }) }) }) }) }) }) }) }) }) }) }) }) })] match { case Tuple1[0] => 1; case Tuple1[1] => (-2); case Tuple1[w276_8] => (-1) })]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
