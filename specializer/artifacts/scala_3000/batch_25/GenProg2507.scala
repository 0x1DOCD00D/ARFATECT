package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2507:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((2 < 2) match { case true => { val v221: Int = (-2); 3 }; case false => { val v8: Int = 0; 0 } })) })
  def f1(x: Int, y: Int): Int = (3 match { case 0 => (-1); case 1 => ((7 match { case 0 => (-2); case 1 => (-1); case w99 => 0 }) match { case 0 => 1; case 1 => f0(0, (-1)); case w614 => (0 / 0) }); case w426 => 0 })
  def f2(x: Int, y: Int): Int = (2 match { case 0 => 0; case 1 => { val v881: Int = x; h1model(2) }; case w687 => ((-1) / ((-2) match { case 0 => 1; case 1 => 7; case w672 => 3 })) })
  def f3(x: Int, y: Int): Int = ({ val v718: Int = (7 * (-1)); (2 match { case 0 => 0; case 1 => 2; case w677 => (-1) }) } * (0 match { case 0 => x; case 1 => h2impl((-2), 0); case w290 => w290 }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((2 < 2) match { case true => (Tuple1[(-2)] match { case Tuple1[v221] => ((v221 == v221) match { case true => 3 }) }); case false => (Tuple1[0] match { case Tuple1[v8] => ((v8 == v8) match { case true => 0 }) }) })] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[3] match { case Tuple1[0] => (-1); case Tuple1[1] => (Tuple1[(Tuple1[7] match { case Tuple1[0] => (-2); case Tuple1[1] => (-1); case Tuple1[w99] => 0 })] match { case Tuple1[0] => 1; case Tuple1[1] => F0[0, (-1)]; case Tuple1[w614] => SafeDiv[0, 0] }); case Tuple1[w426] => 0 }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[2] match { case Tuple1[0] => 0; case Tuple1[1] => (Tuple1[X] match { case Tuple1[v881] => H1[2] }); case Tuple1[w687] => SafeDiv[(-1), (Tuple1[(-2)] match { case Tuple1[0] => 1; case Tuple1[1] => 7; case Tuple1[w672] => 3 })] }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[(7 * (-1))] match { case Tuple1[v718] => ((v718 == v718) match { case true => (Tuple1[2] match { case Tuple1[0] => 0; case Tuple1[1] => 2; case Tuple1[w677] => (-1) }) }) }) * (Tuple1[0] match { case Tuple1[0] => X; case Tuple1[1] => H2[(-2), 0]; case Tuple1[w290] => w290 }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-2)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-2)]
