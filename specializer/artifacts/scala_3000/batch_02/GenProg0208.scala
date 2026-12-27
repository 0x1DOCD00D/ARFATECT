package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0208:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (n % (true match { case true => 7; case false => 3 }))) })
  def f1(x: Int, y: Int): Int = { val v15: Int = ((2 < 0) match { case true => (3 - (-2)); case false => x }); ((!false) match { case true => y; case false => y }) }
  def f2(x: Int, y: Int): Int = ((-2) / ((7 match { case 0 => 0; case 1 => 0; case w910 => 0 }) + h1model((-1))))
  def f3(x: Int, y: Int): Int = ((h2impl(0, 0) match { case 0 => x; case 1 => (true match { case true => 3; case false => 3 }); case w335 => (1 - (-1)) }) - ((!true) match { case true => h2impl(1, (-1)); case false => x }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeMod[N, (true match { case true => 7; case false => 3 })]] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[((2 < 0) match { case true => (3 - (-2)); case false => X })] match { case Tuple1[v15] => (![false] match { case true => Y; case false => Y }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(-2), ((Tuple1[7] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w910] => 0 }) + H1[(-1)])]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[H2[0, 0]] match { case Tuple1[0] => X; case Tuple1[1] => (true match { case true => 3; case false => 3 }); case Tuple1[w335] => (1 - (-1)) }) - (![true] match { case true => H2[1, (-1)]; case false => X }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = ((Tuple1[H2[0, 0]] match { case Tuple1[0] => 2; case Tuple1[1] => 3; case Tuple1[w335_1] => 2 }) - 2)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 0]
