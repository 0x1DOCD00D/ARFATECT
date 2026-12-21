package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0298:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-1) == 0) match { case true => h1model(7); case false => (1 % 0) })) })
  def f1(x: Int, y: Int): Int = (f0(h2impl(3, 3), (false match { case true => 0; case false => 0 })) % (false match { case true => (3 - 3); case false => 1 }))
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = (x match { case 0 => ((2 % (-2)) match { case 0 => { val v294: Int = (-2); (-2) }; case 1 => x }); case 1 => { val v869: Int = (true match { case true => (-1); case false => 1 }); (2 / 1) }; case w40 => (((-1) != (-1)) match { case true => f2(3, 3); case false => ((-1) + (-1)) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (((-1) == 0) match { case true => H1[7]; case false => SafeMod[1, 0] })] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[F0[H1, H2[3, 3], (false match { case true => 0; case false => 0 })], (false match { case true => (3 - 3); case false => 1 })]
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[0] => (SafeMod[2, (-2)] match { case 0 => (Tuple1[(-2)] match { case Tuple1[v294] => ((v294 == v294) match { case true => (-2) }) }); case 1 => X }); case Tuple1[1] => (Tuple1[(true match { case true => (-1); case false => 1 })] match { case Tuple1[v869] => SafeDiv[2, 1] }); case Tuple1[w40] => (((-1) != (-1)) match { case true => F2[3, 3]; case false => ((-1) + (-1)) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-2)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-2)]
