package arfatect.gen.batch21

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2143:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v647: Int = ((-2) % (-1)); ((-2) + 1) }) })
  def f1(x: Int, y: Int): Int = (3 match { case 0 => (x match { case 0 => f0((-2), 0); case 1 => h1model(3); case w503 => (false match { case true => (-1); case false => (-2) }) }); case 1 => x; case w995 => 0 })
  def f2(x: Int, y: Int): Int = { val v893: Int = ((0 - (-2)) % (7 match { case 0 => 0; case 1 => 7 })); (y match { case 0 => (2 / 2); case 1 => (3 / (-2)) }) }
  def f3(x: Int, y: Int): Int = (f1(2, (true match { case true => 7; case false => (-2) })) - ((0 <= 0) match { case true => x; case false => (0 - 0) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[SafeMod[(-2), (-1)]] match { case Tuple1[v647] => ((v647 == v647) match { case true => ((-2) + 1) }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[3] match { case Tuple1[0] => (Tuple1[X] match { case Tuple1[0] => F0[(-2), 0]; case Tuple1[1] => H1[3]; case Tuple1[w503] => (false match { case true => (-1); case false => (-2) }) }); case Tuple1[1] => X; case Tuple1[w995] => 0 }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[SafeMod[(0 - (-2)), (7 match { case 0 => 0; case 1 => 7 })]] match { case Tuple1[v893] => ((v893 == v893) match { case true => (Y match { case 0 => SafeDiv[2, 2]; case 1 => SafeDiv[3, (-2)] }) }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (F1[H1, 2, (true match { case true => 7; case false => (-2) })] - ((0 <= 0) match { case true => X; case false => (0 - 0) }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-2)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-2)]
