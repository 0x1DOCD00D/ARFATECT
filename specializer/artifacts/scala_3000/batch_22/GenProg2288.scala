package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2288:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = ((y / { val v300: Int = (-2); 3 }) match { case 0 => h1model((2 + 2)); case 1 => y })
  def f2(x: Int, y: Int): Int = f1(x, 1)
  def f3(x: Int, y: Int): Int = ({ val v881: Int = ((-1) % (-2)); (true match { case true => (-1); case false => 0 }) } match { case 0 => 0; case 1 => ((3 != 2) match { case true => { val v281: Int = 3; 3 }; case false => y }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = SafeDiv[Y, (Tuple1[(-2)] match { case Tuple1[v300] => ((v300 == v300) match { case true => 3 }) })] match { case 0 => H1[(2 + 2)]; case 1 => Y }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F1[H1, X, 1]
  type F3[X <: Int, Y <: Int] <: Int = (Tuple1[SafeMod[(-1), (-2)]] match { case Tuple1[v881] => ((v881 == v881) match { case true => (true match { case true => (-1); case false => 0 }) }) }) match { case 0 => 0; case 1 => ((3 != 2) match { case true => (Tuple1[3] match { case Tuple1[v281] => ((v281 == v281) match { case true => 3 }) }); case false => Y }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Stuck[(-1)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
