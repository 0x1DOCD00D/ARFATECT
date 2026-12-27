package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0049:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 1) })
  def f1(x: Int, y: Int): Int = (h1model((-2)) * y)
  def f2(x: Int, y: Int): Int = ({ val v656: Int = (false match { case true => (-1); case false => 2 }); y } match { case 0 => (-2); case 1 => h2impl({ val v556: Int = (-1); 2 }, (-1)); case w40 => (f1(0, 2) match { case 0 => h2impl((-1), 2); case 1 => ((-2) - (-2)); case w845 => ((-1) match { case 0 => (-2); case 1 => 0; case w699 => 7 }) }) })
  def f3(x: Int, y: Int): Int = (y / (h2impl(1, 0) * (7 - (-1))))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 1] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (H1[(-2)] * Y)
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(false match { case true => (-1); case false => 2 })] match { case Tuple1[v656] => Y })] match { case Tuple1[0] => (-2); case Tuple1[1] => H2[(Tuple1[(-1)] match { case Tuple1[v556] => ((v556 == v556) match { case true => 2 }) }), (-1)]; case Tuple1[w40] => (Tuple1[F1[H1, 0, 2]] match { case Tuple1[0] => H2[(-1), 2]; case Tuple1[1] => ((-2) - (-2)); case Tuple1[w845] => (Tuple1[(-1)] match { case Tuple1[0] => (-2); case Tuple1[1] => 0; case Tuple1[w699] => 7 }) }) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[Y, (H2[1, 0] * (7 - (-1)))]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = SafeDiv[Y, (H2[1, 0] * 8)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 0]
