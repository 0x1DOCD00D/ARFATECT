package arfatect.gen.batch09

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0947:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model({ val v290: Int = 0; (-2) })) })
  def f1(x: Int, y: Int): Int = (2 match { case 0 => y; case 1 => 3; case w727 => y })
  def f2(x: Int, y: Int): Int = ({ val v365: Int = (false match { case true => 7; case false => 0 }); (-2) } * f0(2, h2impl((-2), 7)))
  def f3(x: Int, y: Int): Int = h1model(((0 / 7) match { case 0 => { val v66: Int = 7; 2 }; case 1 => h2impl(7, 0); case w808 => (0 match { case 0 => 7; case 1 => (-1); case w619 => 0 }) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(Tuple1[0] match { case Tuple1[v290] => ((v290 == v290) match { case true => (-2) }) })]] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[2] match { case Tuple1[0] => Y; case Tuple1[1] => 3; case Tuple1[w727] => Y }
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[(false match { case true => 7; case false => 0 })] match { case Tuple1[v365] => (-2) }) * F0[H1, 2, H2[(-2), 7]])
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H1[(Tuple1[SafeDiv[0, 7]] match { case Tuple1[0] => (Tuple1[7] match { case Tuple1[v66] => ((v66 == v66) match { case true => 2 }) }); case Tuple1[1] => H2[7, 0]; case Tuple1[w808] => (Tuple1[0] match { case Tuple1[0] => 7; case Tuple1[1] => (-1); case Tuple1[w619] => 0 }) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 1]
