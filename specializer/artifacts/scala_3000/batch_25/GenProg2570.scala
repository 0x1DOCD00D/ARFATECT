package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2570:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = (((7 / (-1)) != ((-2) / 3)) match { case true => (2 match { case 0 => h2impl(3, 7); case 1 => h1model(7); case w441 => (0 % 2) }); case false => f0({ val v71: Int = 7; 7 }, (0 / (-1))) })
  def f2(x: Int, y: Int): Int = (({ val v556: Int = (-2); 1 } / ((-2) + (-1))) match { case 0 => h2impl((3 match { case 0 => 7; case 1 => 0; case w423 => 1 }), (true match { case true => 1; case false => 0 })); case 1 => ((7 != 3) match { case true => { val v467: Int = (-1); 2 }; case false => (true match { case true => 0; case false => 2 }) }) })
  def f3(x: Int, y: Int): Int = (1 match { case 0 => ({ val v33: Int = 0; (-1) } match { case 0 => f2((-1), (-1)); case 1 => y }); case 1 => x })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (SafeDiv[7, (-1)] != SafeDiv[(-2), 3]) match { case true => (Tuple1[2] match { case Tuple1[0] => H2[3, 7]; case Tuple1[1] => H1[7]; case Tuple1[w441] => SafeMod[0, 2] }); case false => F0[(Tuple1[7] match { case Tuple1[v71] => ((v71 == v71) match { case true => 7 }) }), SafeDiv[0, (-1)]] }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = SafeDiv[(Tuple1[(-2)] match { case Tuple1[v556] => ((v556 == v556) match { case true => 1 }) }), ((-2) + (-1))] match { case 0 => H2[(Tuple1[3] match { case Tuple1[0] => 7; case Tuple1[1] => 0; case Tuple1[w423] => 1 }), (true match { case true => 1; case false => 0 })]; case 1 => ((7 != 3) match { case true => (Tuple1[(-1)] match { case Tuple1[v467] => ((v467 == v467) match { case true => 2 }) }); case false => (true match { case true => 0; case false => 2 }) }) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = 1 match { case 0 => ((Tuple1[0] match { case Tuple1[v33] => ((v33 == v33) match { case true => (-1) }) }) match { case 0 => F2[H2, (-1), (-1)]; case 1 => Y }); case 1 => X }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
