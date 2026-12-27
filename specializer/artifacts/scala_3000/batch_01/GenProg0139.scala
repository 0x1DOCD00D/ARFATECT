package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0139:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(h1model(1))) })
  def f1(x: Int, y: Int): Int = { val v589: Int = (x / 1); h1model((2 * 3)) }
  def f2(x: Int, y: Int): Int = (({ val v827: Int = 7; 0 } * x) match { case 0 => ({ val v606: Int = 2; 1 } match { case 0 => x; case 1 => (2 - 1); case w799 => (0 match { case 0 => 3; case 1 => 7 }) }); case 1 => (x match { case 0 => x; case 1 => { val v487: Int = 1; 0 }; case w638 => 3 }); case w786 => x })
  def f3(x: Int, y: Int): Int = ({ val v343: Int = y; (false match { case true => 0; case false => 0 }) } - f1(y, (-1)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[H1[1]]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[X, 1]] match { case Tuple1[v589] => ((v589 == v589) match { case true => H1[(2 * 3)] }) }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[((Tuple1[7] match { case Tuple1[v827] => ((v827 == v827) match { case true => 0 }) }) * X)] match { case Tuple1[0] => (Tuple1[(Tuple1[2] match { case Tuple1[v606] => ((v606 == v606) match { case true => 1 }) })] match { case Tuple1[0] => X; case Tuple1[1] => (2 - 1); case Tuple1[w799] => (0 match { case 0 => 3; case 1 => 7 }) }); case Tuple1[1] => (Tuple1[X] match { case Tuple1[0] => X; case Tuple1[1] => (Tuple1[1] match { case Tuple1[v487] => ((v487 == v487) match { case true => 0 }) }); case Tuple1[w638] => 3 }); case Tuple1[w786] => X }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[Y] match { case Tuple1[v343] => (false match { case true => 0; case false => 0 }) }) - F1[H1, Y, (-1)])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = (0 - (Tuple1[SafeDiv[Y, 1]] match { case Tuple1[v589_1] => ((v589_1 == v589_1) match { case true => H1[6] }) }))
  
  // Compile-time obligations (closed TLP + specialized RTLO)
