package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0814:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model((-2)) match { case 0 => 7; case 1 => { val v354: Int = 7; (-2) }; case w963 => { val v824: Int = (-1); (-1) } })) })
  def f1(x: Int, y: Int): Int = ((-1) / (h2impl(0, 3) match { case 0 => f0(1, 7); case 1 => 0; case w112 => { val v411: Int = 7; (-2) } }))
  def f2(x: Int, y: Int): Int = ({ val v559: Int = (true match { case true => (-2); case false => 1 }); ((-1) * 7) } match { case 0 => (-1); case 1 => h2impl({ val v657: Int = 0; 7 }, { val v873: Int = (-1); (-2) }); case w109 => w109 })
  def f3(x: Int, y: Int): Int = 1

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[H1[(-2)]] match { case Tuple1[0] => 7; case Tuple1[1] => (Tuple1[7] match { case Tuple1[v354] => ((v354 == v354) match { case true => (-2) }) }); case Tuple1[w963] => (Tuple1[(-1)] match { case Tuple1[v824] => ((v824 == v824) match { case true => (-1) }) }) })] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(-1), (Tuple1[H2[0, 3]] match { case Tuple1[0] => F0[H1, 1, 7]; case Tuple1[1] => 0; case Tuple1[w112] => (Tuple1[7] match { case Tuple1[v411] => ((v411 == v411) match { case true => (-2) }) }) })]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(true match { case true => (-2); case false => 1 })] match { case Tuple1[v559] => ((-1) * 7) })] match { case Tuple1[0] => (-1); case Tuple1[1] => H2[(Tuple1[0] match { case Tuple1[v657] => ((v657 == v657) match { case true => 7 }) }), (Tuple1[(-1)] match { case Tuple1[v873] => ((v873 == v873) match { case true => (-2) }) })]; case Tuple1[w109] => w109 }
  type F3[X <: Int, Y <: Int] = 1
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 1
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 1]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 1]
