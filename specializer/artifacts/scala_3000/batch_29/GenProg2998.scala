package arfatect.gen.batch29

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2998:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((true match { case true => 0; case false => (-1) }))) })
  def f1(x: Int, y: Int): Int = ({ val v264: Int = (2 % 2); ((-2) % 0) } / y)
  def f2(x: Int, y: Int): Int = (y * (h1model((-1)) match { case 0 => (false match { case true => 0; case false => (-2) }); case 1 => (1 - (-1)) }))
  def f3(x: Int, y: Int): Int = { val v411: Int = ((0 < (-1)) match { case true => h2impl((-1), 0); case false => { val v748: Int = 2; 3 } }); (h2impl(1, (-2)) match { case 0 => (-2); case 1 => x }) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(true match { case true => 0; case false => (-1) })]] }
  type F1[X <: Int, Y <: Int] = SafeDiv[(Tuple1[SafeMod[2, 2]] match { case Tuple1[v264] => ((v264 == v264) match { case true => SafeMod[(-2), 0] }) }), Y]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (Y * (H1[(-1)] match { case 0 => (false match { case true => 0; case false => (-2) }); case 1 => (1 - (-1)) }))
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((0 < (-1)) match { case true => H2[(-1), 0]; case false => (Tuple1[2] match { case Tuple1[v748] => ((v748 == v748) match { case true => 3 }) }) })] match { case Tuple1[v411] => (H2[1, (-2)] match { case 0 => (-2); case 1 => X }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = H2[1, (-2)] match { case 0 => (-2); case 1 => 2 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
