package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1564:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = (y - ((true match { case true => 2; case false => 7 }) * ((-2) * 0)))
  def f2(x: Int, y: Int): Int = f1({ val v741: Int = { val v81: Int = 3; 7 }; 3 }, (x / (false match { case true => 2; case false => 2 })))
  def f3(x: Int, y: Int): Int = h1model(((1 match { case 0 => 0; case 1 => 1; case w588 => (-2) }) * { val v898: Int = (-1); 7 }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = (Y - ((true match { case true => 2; case false => 7 }) * ((-2) * 0)))
  type F2[X <: Int, Y <: Int] = F1[(Tuple1[(Tuple1[3] match { case Tuple1[v81] => ((v81 == v81) match { case true => 7 }) })] match { case Tuple1[v741] => 3 }), SafeDiv[X, (false match { case true => 2; case false => 2 })]]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[((Tuple1[1] match { case Tuple1[0] => 0; case Tuple1[1] => 1; case Tuple1[w588] => (-2) }) * (Tuple1[(-1)] match { case Tuple1[v898] => ((v898 == v898) match { case true => 7 }) }))]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[7]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
