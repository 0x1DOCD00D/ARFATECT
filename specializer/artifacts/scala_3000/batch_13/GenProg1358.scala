package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1358:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((true match { case true => 3; case false => (-2) }) match { case 0 => { val v970: Int = 7; 0 }; case 1 => { val v948: Int = (-2); (-2) } })) })
  def f1(x: Int, y: Int): Int = { val v767: Int = ((0 - (-2)) match { case 0 => 2; case 1 => f0((-1), 1) }); { val v42: Int = f0(2, 2); v42 } }
  def f2(x: Int, y: Int): Int = ((h1model(0) + (false match { case true => 0; case false => (-2) })) - (((-1) <= 1) match { case true => y; case false => (3 match { case 0 => (-2); case 1 => (-2) }) }))
  def f3(x: Int, y: Int): Int = f0(1, 0)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((true match { case true => 3; case false => (-2) }) match { case 0 => (Tuple1[7] match { case Tuple1[v970] => ((v970 == v970) match { case true => 0 }) }); case 1 => (Tuple1[(-2)] match { case Tuple1[v948] => ((v948 == v948) match { case true => (-2) }) }) })] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[((0 - (-2)) match { case 0 => 2; case 1 => F0[(-1), 1] })] match { case Tuple1[v767] => (Tuple1[F0[2, 2]] match { case Tuple1[v42] => ((v42 == v42) match { case true => v42 }) }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((H1[0] + (false match { case true => 0; case false => (-2) })) - (((-1) <= 1) match { case true => Y; case false => (3 match { case 0 => (-2); case 1 => (-2) }) }))
  type F3[X <: Int, Y <: Int] = F0[1, 0]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[Stuck[3]] match { case Tuple1[a_1] => a_1 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
