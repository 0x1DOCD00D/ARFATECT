package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0273:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(0)) })
  def f1(x: Int, y: Int): Int = h1model(((7 < 0) match { case true => { val v382: Int = 0; 0 }; case false => (2 * (-2)) }))
  def f2(x: Int, y: Int): Int = ({ val v334: Int = (true match { case true => (-2); case false => (-1) }); (7 - (-2)) } - ((true match { case true => 0; case false => 0 }) + (0 match { case 0 => 7; case 1 => (-1) })))
  def f3(x: Int, y: Int): Int = (y match { case 0 => ((false || true) match { case true => (1 % 1); case false => (false match { case true => 7; case false => 0 }) }); case 1 => x })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[0]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[((7 < 0) match { case true => (Tuple1[0] match { case Tuple1[v382] => ((v382 == v382) match { case true => 0 }) }); case false => (2 * (-2)) })]
  type F2[X <: Int, Y <: Int] = ((Tuple1[(true match { case true => (-2); case false => (-1) })] match { case Tuple1[v334] => (7 - (-2)) }) - ((true match { case true => 0; case false => 0 }) + (0 match { case 0 => 7; case 1 => (-1) })))
  type F3[X <: Int, Y <: Int] <: Int = Y match { case 0 => ((false || true) match { case true => SafeMod[1, 1]; case false => (false match { case true => 7; case false => 0 }) }); case 1 => X }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Y match { case 0 => 0; case 1 => 2 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
