package arfatect.gen.batch23

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2394:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v273: Int = a; h1model(0) }) })
  def f1(x: Int, y: Int): Int = (({ val v718: Int = 1; 2 } < (false match { case true => (-1); case false => 2 })) match { case true => 7; case false => { val v870: Int = (0 + 2); { val v621: Int = 2; 2 } } })
  def f2(x: Int, y: Int): Int = (-2)
  def f3(x: Int, y: Int): Int = h2impl((true match { case true => x; case false => f2(1, 2) }), y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[A] match { case Tuple1[v273] => H1[0] })] }
  type F1[X <: Int, Y <: Int] <: Int = ((Tuple1[1] match { case Tuple1[v718] => ((v718 == v718) match { case true => 2 }) }) < (false match { case true => (-1); case false => 2 })) match { case true => 7; case false => (Tuple1[(0 + 2)] match { case Tuple1[v870] => ((v870 == v870) match { case true => (Tuple1[2] match { case Tuple1[v621] => ((v621 == v621) match { case true => 2 }) }) }) }) }
  type F2[X <: Int, Y <: Int] = (-2)
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(true match { case true => X; case false => F2[1, 2] }), Y]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[2, Y]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-4)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 5]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 8]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 6]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 5]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 2]
