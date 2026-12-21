package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2819:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (7 + ((-1) + 3))) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = ({ val v930: Int = h2impl(2, 0); (2 match { case 0 => 2; case 1 => (-1); case w711 => (-2) }) } match { case 0 => (((-1) - 1) - y); case 1 => (0 match { case 0 => 0; case 1 => f0(2, (-1)); case w671 => f0(7, 2) }); case w576 => (((-2) % 1) / (0 + (-2))) })
  def f3(x: Int, y: Int): Int = (y + f2(y, { val v391: Int = (-2); 3 }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (7 + ((-1) + 3))] }
  type F1[X <: Int, Y <: Int] = X
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H2[2, 0]] match { case Tuple1[v930] => ((v930 == v930) match { case true => (Tuple1[2] match { case Tuple1[0] => 2; case Tuple1[1] => (-1); case Tuple1[w711] => (-2) }) }) })] match { case Tuple1[0] => (((-1) - 1) - Y); case Tuple1[1] => (Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => F0[2, (-1)]; case Tuple1[w671] => F0[7, 2] }); case Tuple1[w576] => SafeDiv[SafeMod[(-2), 1], (0 + (-2))] }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (Y + F2[H2, Y, (Tuple1[(-2)] match { case Tuple1[v391] => ((v391 == v391) match { case true => 3 }) })])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = (Y + (Tuple1[(Tuple1[H2[2, 0]] match { case Tuple1[v930_1] => ((v930_1 == v930_1) match { case true => (-2) }) })] match { case Tuple1[0] => (-5); case Tuple1[1] => 0; case Tuple1[w576_2] => 0 }))
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 4]
