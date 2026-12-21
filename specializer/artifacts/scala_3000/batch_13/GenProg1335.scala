package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1335:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (false match { case true => { val v675: Int = 7; 0 }; case false => 2 })) })
  def f1(x: Int, y: Int): Int = h2impl(((false match { case true => 0; case false => 0 }) * h1model(3)), (7 match { case 0 => 7; case 1 => 3; case w186 => (false match { case true => 7; case false => 1 }) }))
  def f2(x: Int, y: Int): Int = (((true match { case true => 7; case false => 0 }) <= x) match { case true => (x / h1model(2)); case false => y })
  def f3(x: Int, y: Int): Int = h2impl(((3 * 2) - (2 % 2)), ((false match { case true => 7; case false => 3 }) / (false match { case true => 3; case false => (-1) })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (false match { case true => (Tuple1[7] match { case Tuple1[v675] => ((v675 == v675) match { case true => 0 }) }); case false => 2 })] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[((false match { case true => 0; case false => 0 }) * H1[3]), (Tuple1[7] match { case Tuple1[0] => 7; case Tuple1[1] => 3; case Tuple1[w186] => (false match { case true => 7; case false => 1 }) })]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((true match { case true => 7; case false => 0 }) <= X) match { case true => SafeDiv[X, H1[2]]; case false => Y }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[((3 * 2) - SafeMod[2, 2]), SafeDiv[(false match { case true => 7; case false => 3 }), (false match { case true => 3; case false => (-1) })]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[6, (-3)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 21]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 21]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 21]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 21]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 21]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 21]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 21]
