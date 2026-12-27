package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1428:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = (0 match { case 0 => x; case 1 => 7; case w517 => { val v338: Int = (1 match { case 0 => 3; case 1 => 0; case w863 => (-1) }); (false match { case true => (-2); case false => (-2) }) } })
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = (f0(((-2) - (-1)), { val v305: Int = 1; (-1) }) match { case 0 => y; case 1 => 1; case w278 => (w278 % (false match { case true => 1; case false => 0 })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[0] match { case Tuple1[0] => X; case Tuple1[1] => 7; case Tuple1[w517] => (Tuple1[(Tuple1[1] match { case Tuple1[0] => 3; case Tuple1[1] => 0; case Tuple1[w863] => (-1) })] match { case Tuple1[v338] => (false match { case true => (-2); case false => (-2) }) }) }
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[F0[((-2) - (-1)), (Tuple1[1] match { case Tuple1[v305] => ((v305 == v305) match { case true => (-1) }) })]] match { case Tuple1[0] => Y; case Tuple1[1] => 1; case Tuple1[w278] => SafeMod[w278, (false match { case true => 1; case false => 0 })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeMod[(-1), 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
