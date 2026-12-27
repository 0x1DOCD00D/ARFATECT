package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0317:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 % (-2)) match { case 0 => (7 match { case 0 => (-2); case 1 => 0 }); case 1 => 1; case w389 => (-1) })) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = ((3 == { val v254: Int = 0; 2 }) match { case true => x; case false => y })
  def f3(x: Int, y: Int): Int = (y - f0((0 / 0), { val v248: Int = 7; 7 }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[SafeMod[0, (-2)]] match { case Tuple1[0] => (7 match { case 0 => (-2); case 1 => 0 }); case Tuple1[1] => 1; case Tuple1[w389] => (-1) })] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] <: Int = (3 == (Tuple1[0] match { case Tuple1[v254] => ((v254 == v254) match { case true => 2 }) })) match { case true => X; case false => Y }
  type F3[X <: Int, Y <: Int] = (Y - F0[SafeDiv[0, 0], (Tuple1[7] match { case Tuple1[v248] => ((v248 == v248) match { case true => 7 }) })])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (Y - (Tuple1[SafeDiv[0, 0]] match { case Tuple1[n_1] => ((n_1 == n_1) match { case true => ((n_1 <= 0) match { case true => 7; case false => Resf0_0[(n_1 - 1), Stuck[7]] }) }) }))
  type Resf0_0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[(N - 1), Stuck[7]] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
