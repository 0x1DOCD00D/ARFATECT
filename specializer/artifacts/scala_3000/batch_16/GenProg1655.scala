package arfatect.gen.batch16

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1655:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h2impl(a, (true match { case true => 1; case false => (-1) }))) })
  def f1(x: Int, y: Int): Int = (f0(h2impl(0, 0), 7) % (x / 3))
  def f2(x: Int, y: Int): Int = (h2impl((true match { case true => 0; case false => 3 }), 2) match { case 0 => (((-2) match { case 0 => (-1); case 1 => 1; case w649 => 0 }) + h2impl(0, 0)); case 1 => (h1model(2) match { case 0 => x; case 1 => x; case w100 => w100 }) })
  def f3(x: Int, y: Int): Int = ({ val v459: Int = (0 % (-1)); h2impl(0, 0) } % y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), H2[A, (true match { case true => 1; case false => (-1) })]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[F0[H2, H2[0, 0], 7], SafeDiv[X, 3]]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = H2[(true match { case true => 0; case false => 3 }), 2] match { case 0 => ((Tuple1[(-2)] match { case Tuple1[0] => (-1); case Tuple1[1] => 1; case Tuple1[w649] => 0 }) + H2[0, 0]); case 1 => (Tuple1[H1[2]] match { case Tuple1[0] => X; case Tuple1[1] => X; case Tuple1[w100] => w100 }) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[(Tuple1[SafeMod[0, (-1)]] match { case Tuple1[v459] => ((v459 == v459) match { case true => H2[0, 0] }) }), Y]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = SafeMod[H2[0, 0], Y]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 0]
