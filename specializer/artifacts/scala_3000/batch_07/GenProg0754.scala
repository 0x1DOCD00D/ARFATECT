package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0754:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v629: Int = h2impl(0, 2); h1model(0) }) })
  def f1(x: Int, y: Int): Int = ((!(!false)) match { case true => ((0 match { case 0 => 1; case 1 => 1; case w118 => 3 }) % { val v639: Int = 3; 3 }); case false => 0 })
  def f2(x: Int, y: Int): Int = (((0 % 7) match { case 0 => x; case 1 => (-2) }) - (true match { case true => (true match { case true => (-1); case false => 0 }); case false => ((-1) % 2) }))
  def f3(x: Int, y: Int): Int = x

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, H2, (N - 1), (Tuple1[H2[0, 2]] match { case Tuple1[v629] => ((v629 == v629) match { case true => H1[0] }) })] }
  type F1[X <: Int, Y <: Int] <: Int = ![![false]] match { case true => SafeMod[(Tuple1[0] match { case Tuple1[0] => 1; case Tuple1[1] => 1; case Tuple1[w118] => 3 }), (Tuple1[3] match { case Tuple1[v639] => ((v639 == v639) match { case true => 3 }) })]; case false => 0 }
  type F2[X <: Int, Y <: Int] = ((SafeMod[0, 7] match { case 0 => X; case 1 => (-2) }) - (true match { case true => (true match { case true => (-1); case false => 0 }); case false => SafeMod[(-1), 2] }))
  type F3[X <: Int, Y <: Int] = X
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
