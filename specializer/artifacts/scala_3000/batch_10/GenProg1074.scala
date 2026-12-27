package arfatect.gen.batch10

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1074:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = f0({ val v316: Int = y; 2 }, { val v147: Int = 0; { val v278: Int = 3; 3 } })
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = (((true match { case true => 0; case false => (-1) }) % (0 % 0)) match { case 0 => 1; case 1 => 1; case w933 => f1(7, (true match { case true => 2; case false => (-2) })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = F0[(Tuple1[Y] match { case Tuple1[v316] => 2 }), (Tuple1[0] match { case Tuple1[v147] => ((v147 == v147) match { case true => (Tuple1[3] match { case Tuple1[v278] => ((v278 == v278) match { case true => 3 }) }) }) })]
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[SafeMod[(true match { case true => 0; case false => (-1) }), SafeMod[0, 0]]] match { case Tuple1[0] => 1; case Tuple1[1] => 1; case Tuple1[w933] => F1[7, (true match { case true => 2; case false => (-2) })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[SafeMod[0, SafeMod[0, 0]]] match { case Tuple1[0] => 1; case Tuple1[1] => 1; case Tuple1[w933_1] => 3 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
