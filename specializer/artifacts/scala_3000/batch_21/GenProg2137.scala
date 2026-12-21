package arfatect.gen.batch21

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2137:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v906: Int = (7 match { case 0 => 1; case 1 => 3; case w907 => 2 }); v906 }) })
  def f1(x: Int, y: Int): Int = h2impl((0 / (true match { case true => 1; case false => 1 })), f0(y, { val v186: Int = (-2); 7 }))
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = (7 match { case 0 => { val v498: Int = (7 match { case 0 => (-1); case 1 => 0 }); y }; case 1 => ((2 match { case 0 => 3; case 1 => 0; case w90 => 0 }) * f0(2, 7)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(Tuple1[7] match { case Tuple1[0] => 1; case Tuple1[1] => 3; case Tuple1[w907] => 2 })] match { case Tuple1[v906] => v906 })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[SafeDiv[0, (true match { case true => 1; case false => 1 })], F0[Y, (Tuple1[(-2)] match { case Tuple1[v186] => ((v186 == v186) match { case true => 7 }) })]]
  type F2[X <: Int, Y <: Int] = X
  type F3[X <: Int, Y <: Int] <: Int = 7 match { case 0 => (Tuple1[(7 match { case 0 => (-1); case 1 => 0 })] match { case Tuple1[v498] => Y }); case 1 => ((Tuple1[2] match { case Tuple1[0] => 3; case Tuple1[1] => 0; case Tuple1[w90] => 0 }) * F0[2, 7]) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Stuck[7]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
