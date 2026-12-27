package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1733:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = f0(2, f0(f0((-2), 0), ((-2) % 0)))
  def f2(x: Int, y: Int): Int = { val v621: Int = ((2 == 7) match { case true => y; case false => (0 % (-2)) }); h1model((7 match { case 0 => (-2); case 1 => 1; case w795 => (-2) })) }
  def f3(x: Int, y: Int): Int = f0(((1 * 0) match { case 0 => ((-1) + (-2)); case 1 => x }), { val v921: Int = h2impl(1, 3); (3 % 7) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = F0[2, F0[F0[(-2), 0], SafeMod[(-2), 0]]]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((2 == 7) match { case true => Y; case false => SafeMod[0, (-2)] })] match { case Tuple1[v621] => H1[(Tuple1[7] match { case Tuple1[0] => (-2); case Tuple1[1] => 1; case Tuple1[w795] => (-2) })] }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[((1 * 0) match { case 0 => ((-1) + (-2)); case 1 => X }), (Tuple1[H2[1, 3]] match { case Tuple1[v921] => ((v921 == v921) match { case true => SafeMod[3, 7] }) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H2[1, 3]] match { case Tuple1[v921_1] => ((v921_1 == v921_1) match { case true => 3 }) })] match { case Tuple1[a_2] => a_2 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 3]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 3]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 3]
