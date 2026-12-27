package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0104:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(7)) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = ({ val v610: Int = (false match { case true => (-1); case false => (-2) }); (7 match { case 0 => 7; case 1 => 2; case w872 => 3 }) } match { case 0 => { val v795: Int = (true match { case true => (-1); case false => (-1) }); (7 - 7) }; case 1 => y; case w382 => { val v449: Int = h2impl(0, (-2)); (-1) } })
  def f3(x: Int, y: Int): Int = (h2impl((true match { case true => 1; case false => 0 }), f0(0, (-1))) match { case 0 => 7; case 1 => (x % ((-1) % 0)); case w527 => (x match { case 0 => (7 + 3); case 1 => 0; case w778 => x }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[7]] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(false match { case true => (-1); case false => (-2) })] match { case Tuple1[v610] => (Tuple1[7] match { case Tuple1[0] => 7; case Tuple1[1] => 2; case Tuple1[w872] => 3 }) })] match { case Tuple1[0] => (Tuple1[(true match { case true => (-1); case false => (-1) })] match { case Tuple1[v795] => (7 - 7) }); case Tuple1[1] => Y; case Tuple1[w382] => (Tuple1[H2[0, (-2)]] match { case Tuple1[v449] => ((v449 == v449) match { case true => (-1) }) }) }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[(true match { case true => 1; case false => 0 }), F0[H1, 0, (-1)]]] match { case Tuple1[0] => 7; case Tuple1[1] => SafeMod[X, SafeMod[(-1), 0]]; case Tuple1[w527] => (Tuple1[X] match { case Tuple1[0] => (7 + 3); case Tuple1[1] => 0; case Tuple1[w778] => X }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[1, (-1)]] match { case Tuple1[0] => 7; case Tuple1[1] => SafeMod[2, SafeMod[(-1), 0]]; case Tuple1[w527_1] => 2 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 10]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 2]
