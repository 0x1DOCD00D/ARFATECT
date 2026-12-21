package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0258:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 0) })
  def f1(x: Int, y: Int): Int = (f0(0, f0(7, (-2))) match { case 0 => ((3 != 7) match { case true => 1; case false => (-1) }); case 1 => (h1model(7) - { val v820: Int = (-2); 1 }); case w4 => h2impl({ val v803: Int = 1; (-1) }, (-2)) })
  def f2(x: Int, y: Int): Int = ({ val v463: Int = { val v798: Int = 7; (-2) }; (true match { case true => 0; case false => 3 }) } match { case 0 => (((-1) == 3) match { case true => 0; case false => (1 % (-1)) }); case 1 => f1(2, h2impl(0, 3)); case w770 => f1((3 match { case 0 => (-2); case 1 => 7 }), 3) })
  def f3(x: Int, y: Int): Int = ((x == { val v733: Int = 0; (-2) }) match { case true => h1model(y); case false => { val v731: Int = (0 - (-2)); h1model((-1)) } })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 0] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F0[0, F0[7, (-2)]]] match { case Tuple1[0] => ((3 != 7) match { case true => 1; case false => (-1) }); case Tuple1[1] => (H1[7] - (Tuple1[(-2)] match { case Tuple1[v820] => ((v820 == v820) match { case true => 1 }) })); case Tuple1[w4] => H2[(Tuple1[1] match { case Tuple1[v803] => ((v803 == v803) match { case true => (-1) }) }), (-2)] }
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(Tuple1[7] match { case Tuple1[v798] => ((v798 == v798) match { case true => (-2) }) })] match { case Tuple1[v463] => (true match { case true => 0; case false => 3 }) })] match { case Tuple1[0] => (((-1) == 3) match { case true => 0; case false => SafeMod[1, (-1)] }); case Tuple1[1] => F1[H1, H2, 2, H2[0, 3]]; case Tuple1[w770] => F1[H1, H2, (3 match { case 0 => (-2); case 1 => 7 }), 3] }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (X == (Tuple1[0] match { case Tuple1[v733] => ((v733 == v733) match { case true => (-2) }) })) match { case true => H1[Y]; case false => (Tuple1[(0 - (-2))] match { case Tuple1[v731] => ((v731 == v731) match { case true => H1[(-1)] }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[(-1)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-2)]
