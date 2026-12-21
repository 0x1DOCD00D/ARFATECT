package arfatect.gen.batch20

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2031:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(n)) })
  def f1(x: Int, y: Int): Int = ((-2) match { case 0 => ((0 <= 0) match { case true => f0(1, 7); case false => f0(1, 3) }); case 1 => ({ val v595: Int = 2; (-2) } match { case 0 => 0; case 1 => x }); case w937 => ((3 / 7) match { case 0 => h1model(7); case 1 => (3 match { case 0 => (-2); case 1 => (-2); case w536 => 3 }); case w455 => h2impl(0, 0) }) })
  def f2(x: Int, y: Int): Int = ({ val v354: Int = x; { val v907: Int = 0; 1 } } match { case 0 => { val v924: Int = (3 * 2); v924 }; case 1 => ((7 < 3) match { case true => 0; case false => y }); case w57 => ({ val v443: Int = (-1); 2 } / { val v232: Int = 3; 3 }) })
  def f3(x: Int, y: Int): Int = h1model({ val v608: Int = x; (0 + 2) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[N]] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(-2)] match { case Tuple1[0] => ((0 <= 0) match { case true => F0[H1, 1, 7]; case false => F0[H1, 1, 3] }); case Tuple1[1] => ((Tuple1[2] match { case Tuple1[v595] => ((v595 == v595) match { case true => (-2) }) }) match { case 0 => 0; case 1 => X }); case Tuple1[w937] => (Tuple1[SafeDiv[3, 7]] match { case Tuple1[0] => H1[7]; case Tuple1[1] => (Tuple1[3] match { case Tuple1[0] => (-2); case Tuple1[1] => (-2); case Tuple1[w536] => 3 }); case Tuple1[w455] => H2[0, 0] }) }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[X] match { case Tuple1[v354] => (Tuple1[0] match { case Tuple1[v907] => ((v907 == v907) match { case true => 1 }) }) })] match { case Tuple1[0] => (Tuple1[(3 * 2)] match { case Tuple1[v924] => ((v924 == v924) match { case true => v924 }) }); case Tuple1[1] => ((7 < 3) match { case true => 0; case false => Y }); case Tuple1[w57] => SafeDiv[(Tuple1[(-1)] match { case Tuple1[v443] => ((v443 == v443) match { case true => 2 }) }), (Tuple1[3] match { case Tuple1[v232] => ((v232 == v232) match { case true => 3 }) })] }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(Tuple1[X] match { case Tuple1[v608] => (0 + 2) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 1]
