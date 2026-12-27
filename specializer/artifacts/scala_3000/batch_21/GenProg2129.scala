package arfatect.gen.batch21

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2129:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = { val v393: Int = h2impl(y, 0); x }
  def f2(x: Int, y: Int): Int = (7 - { val v923: Int = (1 match { case 0 => (-1); case 1 => 3; case w620 => 7 }); 2 })
  def f3(x: Int, y: Int): Int = (3 match { case 0 => ((3 * (-1)) match { case 0 => (0 - 0); case 1 => (2 + 3) }); case 1 => y; case w231 => (((-2) / 2) match { case 0 => h1model(2); case 1 => w231; case w281 => h1model((-1)) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[Y, 0]] match { case Tuple1[v393] => ((v393 == v393) match { case true => X }) }
  type F2[X <: Int, Y <: Int] = (7 - (Tuple1[(Tuple1[1] match { case Tuple1[0] => (-1); case Tuple1[1] => 3; case Tuple1[w620] => 7 })] match { case Tuple1[v923] => 2 }))
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[3] match { case Tuple1[0] => ((3 * (-1)) match { case 0 => (0 - 0); case 1 => (2 + 3) }); case Tuple1[1] => Y; case Tuple1[w231] => (Tuple1[SafeDiv[(-2), 2]] match { case Tuple1[0] => H1[2]; case Tuple1[1] => w231; case Tuple1[w281] => H1[(-1)] }) }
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
