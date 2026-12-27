package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2269:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((true match { case true => 0; case false => (-1) }))) })
  def f1(x: Int, y: Int): Int = (-2)
  def f2(x: Int, y: Int): Int = h1model(((true && true) match { case true => (false match { case true => 3; case false => 7 }); case false => 0 }))
  def f3(x: Int, y: Int): Int = ((((-2) % 0) == (false match { case true => 2; case false => 3 })) match { case true => f1({ val v810: Int = (-2); 1 }, 2); case false => (((-1) <= 2) match { case true => (0 match { case 0 => 0; case 1 => 2; case w359 => 7 }); case false => x }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(true match { case true => 0; case false => (-1) })]] }
  type F1[X <: Int, Y <: Int] = (-2)
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[((true && true) match { case true => (false match { case true => 3; case false => 7 }); case false => 0 })]
  type F3[X <: Int, Y <: Int] <: Int = (SafeMod[(-2), 0] == (false match { case true => 2; case false => 3 })) match { case true => F1[(Tuple1[(-2)] match { case Tuple1[v810] => ((v810 == v810) match { case true => 1 }) }), 2]; case false => (((-1) <= 2) match { case true => (Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => 2; case Tuple1[w359] => 7 }); case false => X }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = (SafeMod[(-2), 0] == 3) match { case true => (-2); case false => 0 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
