package arfatect.gen.batch27

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2794:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = 1
  def f2(x: Int, y: Int): Int = f1(x, ((3 % 7) match { case 0 => { val v8: Int = (-1); (-1) }; case 1 => (0 - 0) }))
  def f3(x: Int, y: Int): Int = ((f2(0, 1) != (false match { case true => 0; case false => 7 })) match { case true => ((true || false) match { case true => (2 - 7); case false => x }); case false => f1(f1(2, (-2)), (false match { case true => 3; case false => 1 })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] = 1
  type F2[X <: Int, Y <: Int] = F1[X, (SafeMod[3, 7] match { case 0 => (Tuple1[(-1)] match { case Tuple1[v8] => ((v8 == v8) match { case true => (-1) }) }); case 1 => (0 - 0) })]
  type F3[X <: Int, Y <: Int] <: Int = (F2[0, 1] != (false match { case true => 0; case false => 7 })) match { case true => ((true || false) match { case true => (2 - 7); case false => X }); case false => F1[F1[2, (-2)], (false match { case true => 3; case false => 1 })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = ((Tuple1[Stuck[3]] match { case Tuple1[y_1] => 1 }) != 7) match { case true => (-5); case false => 1 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
