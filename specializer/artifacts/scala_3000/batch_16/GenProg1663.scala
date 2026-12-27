package arfatect.gen.batch16

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1663:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 match { case 0 => 7; case 1 => 7 }) match { case 0 => ((-1) - 0); case 1 => (true match { case true => 3; case false => 1 }); case w624 => n })) })
  def f1(x: Int, y: Int): Int = (7 match { case 0 => { val v686: Int = y; { val v223: Int = 2; (-1) } }; case 1 => ((3 < 0) match { case true => h2impl(2, (-1)); case false => y }); case w802 => y })
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = ({ val v913: Int = y; (2 - (-1)) } % h2impl({ val v908: Int = 3; 1 }, x))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(0 match { case 0 => 7; case 1 => 7 })] match { case Tuple1[0] => ((-1) - 0); case Tuple1[1] => (true match { case true => 3; case false => 1 }); case Tuple1[w624] => N })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[7] match { case Tuple1[0] => (Tuple1[Y] match { case Tuple1[v686] => (Tuple1[2] match { case Tuple1[v223] => ((v223 == v223) match { case true => (-1) }) }) }); case Tuple1[1] => ((3 < 0) match { case true => H2[2, (-1)]; case false => Y }); case Tuple1[w802] => Y }
  type F2[X <: Int, Y <: Int] = Y
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[(Tuple1[Y] match { case Tuple1[v913] => (2 - (-1)) }), H2[(Tuple1[3] match { case Tuple1[v908] => ((v908 == v908) match { case true => 1 }) }), X]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = SafeMod[3, H2[1, 2]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 3]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 0]
