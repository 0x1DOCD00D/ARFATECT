package arfatect.gen.batch29

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2981:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v766: Int = n; { val v904: Int = 2; (-2) } }) })
  def f1(x: Int, y: Int): Int = ((0 match { case 0 => { val v213: Int = 1; 1 }; case 1 => (false match { case true => 7; case false => 3 }); case w151 => w151 }) match { case 0 => h2impl((true match { case true => 0; case false => 2 }), (3 match { case 0 => 7; case 1 => 1; case w644 => (-1) })); case 1 => f0(x, (false match { case true => (-2); case false => 3 })); case w727 => ((true match { case true => (-2); case false => (-1) }) - x) })
  def f2(x: Int, y: Int): Int = h1model(((false || false) match { case true => h2impl((-1), (-1)); case false => h2impl(7, 3) }))
  def f3(x: Int, y: Int): Int = (((2 <= 1) match { case true => (false match { case true => 3; case false => 2 }); case false => { val v139: Int = 2; 7 } }) - f2((7 + 0), (2 - 2)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[N] match { case Tuple1[v766] => (Tuple1[2] match { case Tuple1[v904] => ((v904 == v904) match { case true => (-2) }) }) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[0] match { case Tuple1[0] => (Tuple1[1] match { case Tuple1[v213] => ((v213 == v213) match { case true => 1 }) }); case Tuple1[1] => (false match { case true => 7; case false => 3 }); case Tuple1[w151] => w151 })] match { case Tuple1[0] => H2[(true match { case true => 0; case false => 2 }), (Tuple1[3] match { case Tuple1[0] => 7; case Tuple1[1] => 1; case Tuple1[w644] => (-1) })]; case Tuple1[1] => F0[X, (false match { case true => (-2); case false => 3 })]; case Tuple1[w727] => ((true match { case true => (-2); case false => (-1) }) - X) }
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H1[((false || false) match { case true => H2[(-1), (-1)]; case false => H2[7, 3] })]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (((2 <= 1) match { case true => (false match { case true => 3; case false => 2 }); case false => (Tuple1[2] match { case Tuple1[v139] => ((v139 == v139) match { case true => 7 }) }) }) - F2[H1, H2, (7 + 0), (2 - 2)])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = (7 - H1[H2[7, 3]])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
