package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0174:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model(3) % a)) })
  def f1(x: Int, y: Int): Int = h2impl({ val v770: Int = x; ((-2) match { case 0 => 2; case 1 => (-2); case w217 => 3 }) }, f0(f0((-2), 2), 2))
  def f2(x: Int, y: Int): Int = ({ val v677: Int = x; h2impl(7, 3) } - 2)
  def f3(x: Int, y: Int): Int = f2(((false match { case true => 2; case false => 1 }) match { case 0 => 2; case 1 => x; case w162 => f1(3, 3) }), ((7 match { case 0 => 7; case 1 => 0 }) * { val v198: Int = 7; (-1) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), SafeMod[H1[3], A]] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(Tuple1[X] match { case Tuple1[v770] => (Tuple1[(-2)] match { case Tuple1[0] => 2; case Tuple1[1] => (-2); case Tuple1[w217] => 3 }) }), F0[H1, F0[H1, (-2), 2], 2]]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[X] match { case Tuple1[v677] => H2[7, 3] }) - 2)
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F2[H2, (Tuple1[(false match { case true => 2; case false => 1 })] match { case Tuple1[0] => 2; case Tuple1[1] => X; case Tuple1[w162] => F1[H1, H2, 3, 3] }), ((7 match { case 0 => 7; case 1 => 0 }) * (Tuple1[7] match { case Tuple1[v198] => ((v198 == v198) match { case true => (-1) }) }))]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Stuck[7] * (-1))] match { case Tuple1[y_1] => ((y_1 == y_1) match { case true => (H2[7, 3] - 2) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
