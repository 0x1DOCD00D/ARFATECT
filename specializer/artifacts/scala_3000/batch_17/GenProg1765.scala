package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1765:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((-2))) })
  def f1(x: Int, y: Int): Int = 3
  def f2(x: Int, y: Int): Int = ((1 <= { val v396: Int = 0; 0 }) match { case true => (f0(1, 0) match { case 0 => x; case 1 => h1model(3); case w116 => h1model((-2)) }); case false => x })
  def f3(x: Int, y: Int): Int = ((x != 7) match { case true => x; case false => h2impl({ val v21: Int = 0; 3 }, x) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(-2)]] }
  type F1[X <: Int, Y <: Int] = 3
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (1 <= (Tuple1[0] match { case Tuple1[v396] => ((v396 == v396) match { case true => 0 }) })) match { case true => (Tuple1[F0[H1, 1, 0]] match { case Tuple1[0] => X; case Tuple1[1] => H1[3]; case Tuple1[w116] => H1[(-2)] }); case false => X }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (X != 7) match { case true => X; case false => H2[(Tuple1[0] match { case Tuple1[v21] => ((v21 == v21) match { case true => 3 }) }), X] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
