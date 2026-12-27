package arfatect.gen.batch27

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2746:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v119: Int = (3 match { case 0 => 3; case 1 => 7; case w335 => 7 }); ((-2) % 2) }) })
  def f1(x: Int, y: Int): Int = f0((false match { case true => h2impl((-1), 3); case false => (2 match { case 0 => 0; case 1 => 2; case w403 => 7 }) }), (-1))
  def f2(x: Int, y: Int): Int = (((3 < 3) && (7 == 0)) match { case true => ((0 match { case 0 => (-2); case 1 => (-1) }) % 7); case false => ((0 <= 3) match { case true => x; case false => (true match { case true => 0; case false => 0 }) }) })
  def f3(x: Int, y: Int): Int = { val v419: Int = h1model(((-2) * 0)); (-2) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(Tuple1[3] match { case Tuple1[0] => 3; case Tuple1[1] => 7; case Tuple1[w335] => 7 })] match { case Tuple1[v119] => SafeMod[(-2), 2] })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[(false match { case true => H2[(-1), 3]; case false => (Tuple1[2] match { case Tuple1[0] => 0; case Tuple1[1] => 2; case Tuple1[w403] => 7 }) }), (-1)]
  type F2[X <: Int, Y <: Int] <: Int = ((3 < 3) && (7 == 0)) match { case true => SafeMod[(0 match { case 0 => (-2); case 1 => (-1) }), 7]; case false => ((0 <= 3) match { case true => X; case false => (true match { case true => 0; case false => 0 }) }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[((-2) * 0)]] match { case Tuple1[v419] => ((v419 == v419) match { case true => (-2) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[0]] match { case Tuple1[v419_1] => ((v419_1 == v419_1) match { case true => (-2) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-2)]
