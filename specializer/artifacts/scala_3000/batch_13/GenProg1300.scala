package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1300:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-2) < (-2)) match { case true => n; case false => ((-1) match { case 0 => 3; case 1 => 7 }) })) })
  def f1(x: Int, y: Int): Int = f0({ val v397: Int = h1model((-1)); h2impl(2, 7) }, { val v540: Int = (2 / 2); 7 })
  def f2(x: Int, y: Int): Int = 7
  def f3(x: Int, y: Int): Int = h1model((x match { case 0 => (false match { case true => 3; case false => 3 }); case 1 => (2 match { case 0 => 2; case 1 => (-2); case w458 => 0 }) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (((-2) < (-2)) match { case true => N; case false => ((-1) match { case 0 => 3; case 1 => 7 }) })] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[(Tuple1[H1[(-1)]] match { case Tuple1[v397] => ((v397 == v397) match { case true => H2[2, 7] }) }), (Tuple1[SafeDiv[2, 2]] match { case Tuple1[v540] => ((v540 == v540) match { case true => 7 }) })]
  type F2[X <: Int, Y <: Int] = 7
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(X match { case 0 => (false match { case true => 3; case false => 3 }); case 1 => (Tuple1[2] match { case Tuple1[0] => 2; case Tuple1[1] => (-2); case Tuple1[w458] => 0 }) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[Stuck[2]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 6]
