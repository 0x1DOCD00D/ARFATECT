package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1325:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ({ val v742: Int = 1; 1 } * (0 % (-1)))) })
  def f1(x: Int, y: Int): Int = 1
  def f2(x: Int, y: Int): Int = (7 * ({ val v471: Int = 0; 7 } match { case 0 => { val v897: Int = 2; (-1) }; case 1 => (true match { case true => 1; case false => (-2) }) }))
  def f3(x: Int, y: Int): Int = ((x <= f0(0, 0)) match { case true => f0({ val v413: Int = 2; 1 }, (true match { case true => (-1); case false => 0 })); case false => (x % f0(7, (-2))) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((Tuple1[1] match { case Tuple1[v742] => ((v742 == v742) match { case true => 1 }) }) * SafeMod[0, (-1)])] }
  type F1[X <: Int, Y <: Int] = 1
  type F2[X <: Int, Y <: Int] = (7 * ((Tuple1[0] match { case Tuple1[v471] => ((v471 == v471) match { case true => 7 }) }) match { case 0 => (Tuple1[2] match { case Tuple1[v897] => ((v897 == v897) match { case true => (-1) }) }); case 1 => (true match { case true => 1; case false => (-2) }) }))
  type F3[X <: Int, Y <: Int] <: Int = (X <= F0[0, 0]) match { case true => F0[(Tuple1[2] match { case Tuple1[v413] => ((v413 == v413) match { case true => 1 }) }), (true match { case true => (-1); case false => 0 })]; case false => SafeMod[X, F0[7, (-2)]] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeMod[2, 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
