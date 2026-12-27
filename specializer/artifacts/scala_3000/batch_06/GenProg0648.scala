package arfatect.gen.batch06

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0648:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(h2impl(7, 0))) })
  def f1(x: Int, y: Int): Int = f0(((7 != 1) match { case true => x; case false => (true match { case true => 0; case false => (-2) }) }), (y match { case 0 => (2 / 7); case 1 => (1 / 1) }))
  def f2(x: Int, y: Int): Int = (f0((-1), ((-2) / 1)) match { case 0 => (-1); case 1 => ({ val v656: Int = (-1); (-2) } match { case 0 => (true match { case true => 0; case false => 2 }); case 1 => (true match { case true => 7; case false => 3 }); case w351 => y }); case w542 => ((0 - 0) / 1) })
  def f3(x: Int, y: Int): Int = { val v693: Int = ((-2) % h1model(2)); f1(h2impl(0, 3), (true match { case true => 7; case false => 7 })) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, H2, (N - 1), H1[H2[7, 0]]] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, H2, ((7 != 1) match { case true => X; case false => (true match { case true => 0; case false => (-2) }) }), (Y match { case 0 => SafeDiv[2, 7]; case 1 => SafeDiv[1, 1] })]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F0[H1, H2, (-1), SafeDiv[(-2), 1]]] match { case Tuple1[0] => (-1); case Tuple1[1] => (Tuple1[(Tuple1[(-1)] match { case Tuple1[v656] => ((v656 == v656) match { case true => (-2) }) })] match { case Tuple1[0] => (true match { case true => 0; case false => 2 }); case Tuple1[1] => (true match { case true => 7; case false => 3 }); case Tuple1[w351] => Y }); case Tuple1[w542] => SafeDiv[(0 - 0), 1] }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[SafeMod[(-2), H1[2]]] match { case Tuple1[v693] => ((v693 == v693) match { case true => F1[H1, H2, H2[0, 3], (true match { case true => 7; case false => 7 })] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[SafeMod[(-2), H1[2]]] match { case Tuple1[v693_1] => ((v693_1 == v693_1) match { case true => (Tuple1[H2[0, 3]] match { case Tuple1[x_2] => ((x_2 == x_2) match { case true => (Tuple1[Stuck[7]] match { case Tuple1[a_3] => ((x_2 <= 0) match { case true => a_3; case false => Resf0_0[H1, H2, (x_2 - 1), H1[H2[7, 0]]] }) }) }) }) }) }
  type Resf0_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[H1, H2, (N - 1), H1[H2[7, 0]]] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
