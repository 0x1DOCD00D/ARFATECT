package arfatect.gen.batch16

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1653:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((0 - 7))) })
  def f1(x: Int, y: Int): Int = (((1 < 7) match { case true => (true match { case true => 3; case false => (-2) }); case false => (-1) }) match { case 0 => (-2); case 1 => { val v395: Int = h1model(7); f0(3, 7) }; case w760 => (f0(2, 1) % 0) })
  def f2(x: Int, y: Int): Int = f1((0 match { case 0 => x; case 1 => y }), y)
  def f3(x: Int, y: Int): Int = ((2 < (3 * (-1))) match { case true => h2impl((7 + 7), f1((-1), 0)); case false => (0 - ((-1) match { case 0 => 3; case 1 => 2; case w61 => 0 })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(0 - 7)]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((1 < 7) match { case true => (true match { case true => 3; case false => (-2) }); case false => (-1) })] match { case Tuple1[0] => (-2); case Tuple1[1] => (Tuple1[H1[7]] match { case Tuple1[v395] => ((v395 == v395) match { case true => F0[H1, 3, 7] }) }); case Tuple1[w760] => SafeMod[F0[H1, 2, 1], 0] }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F1[H1, (0 match { case 0 => X; case 1 => Y }), Y]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (2 < (3 * (-1))) match { case true => H2[(7 + 7), F1[H1, (-1), 0]]; case false => (0 - (Tuple1[(-1)] match { case Tuple1[0] => 3; case Tuple1[1] => 2; case Tuple1[w61] => 0 })) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
