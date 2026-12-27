package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1192:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((-1) - (-2))) })
  def f1(x: Int, y: Int): Int = ((!(false && false)) match { case true => ({ val v8: Int = 3; (-2) } % y); case false => { val v308: Int = (0 match { case 0 => (-1); case 1 => 2 }); x } })
  def f2(x: Int, y: Int): Int = ((7 <= ((-1) match { case 0 => 0; case 1 => 1; case w451 => 7 })) match { case true => ((true match { case true => 0; case false => (-1) }) * { val v144: Int = (-2); 0 }); case false => 1 })
  def f3(x: Int, y: Int): Int = ((((-2) match { case 0 => 3; case 1 => 1; case w222 => 0 }) match { case 0 => (1 % 0); case 1 => x }) % h1model(0))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((-1) - (-2))] }
  type F1[X <: Int, Y <: Int] <: Int = ![(false && false)] match { case true => SafeMod[(Tuple1[3] match { case Tuple1[v8] => ((v8 == v8) match { case true => (-2) }) }), Y]; case false => (Tuple1[(0 match { case 0 => (-1); case 1 => 2 })] match { case Tuple1[v308] => X }) }
  type F2[X <: Int, Y <: Int] <: Int = (7 <= (Tuple1[(-1)] match { case Tuple1[0] => 0; case Tuple1[1] => 1; case Tuple1[w451] => 7 })) match { case true => ((true match { case true => 0; case false => (-1) }) * (Tuple1[(-2)] match { case Tuple1[v144] => ((v144 == v144) match { case true => 0 }) })); case false => 1 }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[((Tuple1[(-2)] match { case Tuple1[0] => 3; case Tuple1[1] => 1; case Tuple1[w222] => 0 }) match { case 0 => SafeMod[1, 0]; case 1 => X }), H1[0]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = SafeMod[SafeMod[1, 0], H1[0]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
