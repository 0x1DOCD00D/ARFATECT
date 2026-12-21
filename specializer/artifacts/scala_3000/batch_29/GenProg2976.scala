package arfatect.gen.batch29

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2976:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v43: Int = h1model(0); 2 }) })
  def f1(x: Int, y: Int): Int = (x match { case 0 => (((-2) == (-2)) match { case true => h1model(0); case false => y }); case 1 => (x match { case 0 => (-2); case 1 => (3 % 1) }); case w645 => ((0 + 7) match { case 0 => x; case 1 => x; case w582 => x }) })
  def f2(x: Int, y: Int): Int = (x match { case 0 => (f1((-2), (-1)) match { case 0 => (0 match { case 0 => 1; case 1 => (-1); case w679 => 0 }); case 1 => { val v245: Int = (-1); (-2) } }); case 1 => y; case w435 => y })
  def f3(x: Int, y: Int): Int = ((!(false || true)) match { case true => h2impl(1, y); case false => f2(h2impl(1, 7), f0((-2), (-2))) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[H1[0]] match { case Tuple1[v43] => ((v43 == v43) match { case true => 2 }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[0] => (((-2) == (-2)) match { case true => H1[0]; case false => Y }); case Tuple1[1] => (X match { case 0 => (-2); case 1 => SafeMod[3, 1] }); case Tuple1[w645] => (Tuple1[(0 + 7)] match { case Tuple1[0] => X; case Tuple1[1] => X; case Tuple1[w582] => X }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[0] => (F1[H1, (-2), (-1)] match { case 0 => (Tuple1[0] match { case Tuple1[0] => 1; case Tuple1[1] => (-1); case Tuple1[w679] => 0 }); case 1 => (Tuple1[(-1)] match { case Tuple1[v245] => ((v245 == v245) match { case true => (-2) }) }) }); case Tuple1[1] => Y; case Tuple1[w435] => Y }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![(false || true)] match { case true => H2[1, Y]; case false => F2[H1, H2[1, 7], F0[H1, (-2), (-2)]] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[1, 7]] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => (Tuple1[x_1] match { case Tuple1[0] => ((-2) match { case 0 => 1; case 1 => (-2) }); case Tuple1[1] => (-2); case Tuple1[w435_2] => (-2) }) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-2)]
