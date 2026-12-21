package arfatect.gen.batch29

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2922:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = (((0 == 0) match { case true => (0 * 0); case false => (1 / 3) }) + 2)
  def f2(x: Int, y: Int): Int = (f1(x, { val v730: Int = 0; 0 }) match { case 0 => { val v840: Int = (true match { case true => (-1); case false => 7 }); v840 }; case 1 => x; case w278 => ({ val v107: Int = 0; (-1) } match { case 0 => x; case 1 => h1model(1); case w88 => (0 + 0) }) })
  def f3(x: Int, y: Int): Int = { val v201: Int = f2((true match { case true => (-1); case false => 3 }), ((-1) * 0)); h1model((-2)) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] = (((0 == 0) match { case true => (0 * 0); case false => SafeDiv[1, 3] }) + 2)
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F1[X, (Tuple1[0] match { case Tuple1[v730] => ((v730 == v730) match { case true => 0 }) })]] match { case Tuple1[0] => (Tuple1[(true match { case true => (-1); case false => 7 })] match { case Tuple1[v840] => v840 }); case Tuple1[1] => X; case Tuple1[w278] => (Tuple1[(Tuple1[0] match { case Tuple1[v107] => ((v107 == v107) match { case true => (-1) }) })] match { case Tuple1[0] => X; case Tuple1[1] => H1[1]; case Tuple1[w88] => (0 + 0) }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F2[H1, (true match { case true => (-1); case false => 3 }), ((-1) * 0)]] match { case Tuple1[v201] => ((v201 == v201) match { case true => H1[(-2)] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[(-2)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 1]
