package arfatect.gen.batch29

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2958:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(2)) })
  def f1(x: Int, y: Int): Int = (h1model(y) * 3)
  def f2(x: Int, y: Int): Int = (((0 match { case 0 => 2; case 1 => 1; case w925 => (-1) }) / { val v475: Int = (-1); 3 }) match { case 0 => ((true match { case true => 0; case false => 3 }) match { case 0 => 7; case 1 => f0((-1), 2); case w278 => (0 match { case 0 => 3; case 1 => 2 }) }); case 1 => 0; case w285 => w285 })
  def f3(x: Int, y: Int): Int = (y match { case 0 => h1model({ val v657: Int = 0; 3 }); case 1 => ((0 match { case 0 => 3; case 1 => (-1); case w696 => 3 }) match { case 0 => x; case 1 => y; case w214 => x }); case w885 => (w885 match { case 0 => (0 * 2); case 1 => (7 match { case 0 => 0; case 1 => 1 }) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[2]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (H1[Y] * 3)
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[(Tuple1[0] match { case Tuple1[0] => 2; case Tuple1[1] => 1; case Tuple1[w925] => (-1) }), (Tuple1[(-1)] match { case Tuple1[v475] => ((v475 == v475) match { case true => 3 }) })]] match { case Tuple1[0] => (Tuple1[(true match { case true => 0; case false => 3 })] match { case Tuple1[0] => 7; case Tuple1[1] => F0[H1, (-1), 2]; case Tuple1[w278] => (0 match { case 0 => 3; case 1 => 2 }) }); case Tuple1[1] => 0; case Tuple1[w285] => w285 }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => H1[(Tuple1[0] match { case Tuple1[v657] => ((v657 == v657) match { case true => 3 }) })]; case Tuple1[1] => (Tuple1[(Tuple1[0] match { case Tuple1[0] => 3; case Tuple1[1] => (-1); case Tuple1[w696] => 3 })] match { case Tuple1[0] => X; case Tuple1[1] => Y; case Tuple1[w214] => X }); case Tuple1[w885] => (w885 match { case 0 => (0 * 2); case 1 => (7 match { case 0 => 0; case 1 => 1 }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => H1[3]; case Tuple1[1] => 2; case Tuple1[w885_1] => (w885_1 match { case 0 => 0; case 1 => Stuck[7] }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 2]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 6]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 2]
