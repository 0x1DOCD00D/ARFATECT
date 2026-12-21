package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0867:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((-1) match { case 0 => (true match { case true => (-2); case false => 2 }); case 1 => h1model(1) })) })
  def f1(x: Int, y: Int): Int = h1model(((3 + (-1)) match { case 0 => (2 * 0); case 1 => h2impl(7, 0); case w129 => h1model(7) }))
  def f2(x: Int, y: Int): Int = f0(f0({ val v130: Int = (-1); 3 }, (2 % (-1))), 2)
  def f3(x: Int, y: Int): Int = (({ val v52: Int = (-1); (-2) } * x) % ((0 % 0) % h1model(3)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), ((-1) match { case 0 => (true match { case true => (-2); case false => 2 }); case 1 => H1[1] })] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H1[(Tuple1[(3 + (-1))] match { case Tuple1[0] => (2 * 0); case Tuple1[1] => H2[7, 0]; case Tuple1[w129] => H1[7] })]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, F0[H1, (Tuple1[(-1)] match { case Tuple1[v130] => ((v130 == v130) match { case true => 3 }) }), SafeMod[2, (-1)]], 2]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[((Tuple1[(-1)] match { case Tuple1[v52] => ((v52 == v52) match { case true => (-2) }) }) * X), SafeMod[SafeMod[0, 0], H1[3]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = SafeMod[(-4), SafeMod[SafeMod[0, 0], H1[3]]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
