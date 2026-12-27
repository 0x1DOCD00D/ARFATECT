package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1173:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(2)) })
  def f1(x: Int, y: Int): Int = (true match { case true => ((2 % 7) % { val v764: Int = 0; 3 }); case false => 1 })
  def f2(x: Int, y: Int): Int = ({ val v794: Int = x; h1model((-2)) } - { val v723: Int = (7 match { case 0 => 0; case 1 => (-2) }); ((-1) match { case 0 => 1; case 1 => 2 }) })
  def f3(x: Int, y: Int): Int = (((true || true) && (0 != 0)) match { case true => 2; case false => (x match { case 0 => (true match { case true => (-1); case false => 0 }); case 1 => (0 / 3); case w828 => h2impl(1, 0) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[2]] }
  type F1[X <: Int, Y <: Int] <: Int = true match { case true => SafeMod[SafeMod[2, 7], (Tuple1[0] match { case Tuple1[v764] => ((v764 == v764) match { case true => 3 }) })]; case false => 1 }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[X] match { case Tuple1[v794] => H1[(-2)] }) - (Tuple1[(7 match { case 0 => 0; case 1 => (-2) })] match { case Tuple1[v723] => ((-1) match { case 0 => 1; case 1 => 2 }) }))
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((true || true) && (0 != 0)) match { case true => 2; case false => (Tuple1[X] match { case Tuple1[0] => (true match { case true => (-1); case false => 0 }); case Tuple1[1] => SafeDiv[0, 3]; case Tuple1[w828] => H2[1, 0] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[1, 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 3]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 3]
