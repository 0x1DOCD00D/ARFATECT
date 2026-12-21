package arfatect.gen.batch05

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0529:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model((-2)) * (false match { case true => 0; case false => 0 }))) })
  def f1(x: Int, y: Int): Int = (((3 * 3) / f0(7, 7)) match { case 0 => x; case 1 => (0 / y) })
  def f2(x: Int, y: Int): Int = { val v17: Int = (y match { case 0 => (0 % 0); case 1 => y; case w519 => (0 + 7) }); { val v686: Int = x; h2impl(0, 0) } }
  def f3(x: Int, y: Int): Int = h2impl(h1model(x), { val v292: Int = x; (false match { case true => 0; case false => (-1) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (H1[(-2)] * (false match { case true => 0; case false => 0 }))] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = SafeDiv[(3 * 3), F0[H1, 7, 7]] match { case 0 => X; case 1 => SafeDiv[0, Y] }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[Y] match { case Tuple1[0] => SafeMod[0, 0]; case Tuple1[1] => Y; case Tuple1[w519] => (0 + 7) })] match { case Tuple1[v17] => (Tuple1[X] match { case Tuple1[v686] => H2[0, 0] }) }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[H1[X], (Tuple1[X] match { case Tuple1[v292] => (false match { case true => 0; case false => (-1) }) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[H1[2], (-1)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-5)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-8)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 4]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= 4]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= 4]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= 4]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= 4]
