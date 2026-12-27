package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1587:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model({ val v294: Int = (-2); 3 })) })
  def f1(x: Int, y: Int): Int = (((-2) match { case 0 => x; case 1 => (false match { case true => 0; case false => (-2) }); case w347 => x }) match { case 0 => (y match { case 0 => x; case 1 => (2 + 0); case w358 => h1model(0) }); case 1 => ((1 - 1) match { case 0 => (2 + 0); case 1 => y }); case w808 => y })
  def f2(x: Int, y: Int): Int = ((y == y) match { case true => (x % 0); case false => { val v915: Int = (true match { case true => 1; case false => 0 }); f0(0, (-1)) } })
  def f3(x: Int, y: Int): Int = ((1 + f0(0, 0)) % f1((-2), 0))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(Tuple1[(-2)] match { case Tuple1[v294] => ((v294 == v294) match { case true => 3 }) })]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(-2)] match { case Tuple1[0] => X; case Tuple1[1] => (false match { case true => 0; case false => (-2) }); case Tuple1[w347] => X })] match { case Tuple1[0] => (Tuple1[Y] match { case Tuple1[0] => X; case Tuple1[1] => (2 + 0); case Tuple1[w358] => H1[0] }); case Tuple1[1] => ((1 - 1) match { case 0 => (2 + 0); case 1 => Y }); case Tuple1[w808] => Y }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (Y == Y) match { case true => SafeMod[X, 0]; case false => (Tuple1[(true match { case true => 1; case false => 0 })] match { case Tuple1[v915] => F0[H1, 0, (-1)] }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[(1 + F0[H1, 0, 0]), F1[H1, (-2), 0]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeMod[1, 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
