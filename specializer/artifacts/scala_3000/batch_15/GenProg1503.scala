package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1503:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((1 / 2) % { val v649: Int = 3; 0 })) })
  def f1(x: Int, y: Int): Int = (-1)
  def f2(x: Int, y: Int): Int = 0
  def f3(x: Int, y: Int): Int = (y match { case 0 => ((0 == (-2)) match { case true => (true match { case true => 1; case false => 7 }); case false => (1 + 7) }); case 1 => (true match { case true => (7 match { case 0 => (-2); case 1 => 0 }); case false => (0 - 0) }); case w996 => ({ val v717: Int = 1; 2 } match { case 0 => x; case 1 => w996 }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeMod[SafeDiv[1, 2], (Tuple1[3] match { case Tuple1[v649] => ((v649 == v649) match { case true => 0 }) })]] }
  type F1[X <: Int, Y <: Int] = (-1)
  type F2[X <: Int, Y <: Int] = 0
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => ((0 == (-2)) match { case true => (true match { case true => 1; case false => 7 }); case false => (1 + 7) }); case Tuple1[1] => (true match { case true => (7 match { case 0 => (-2); case 1 => 0 }); case false => (0 - 0) }); case Tuple1[w996] => ((Tuple1[1] match { case Tuple1[v717] => ((v717 == v717) match { case true => 2 }) }) match { case 0 => X; case 1 => w996 }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => 8; case Tuple1[1] => Stuck[7]; case Tuple1[w996_1] => Stuck[2] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val rtloCheck1 = summon[Resf3_0[0] =:= 8]
