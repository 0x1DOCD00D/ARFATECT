package arfatect.gen.batch18

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1862:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (7 % 2)) })
  def f1(x: Int, y: Int): Int = ({ val v210: Int = h1model((-1)); { val v752: Int = 7; 0 } } match { case 0 => (-2); case 1 => x; case w800 => x })
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = ((y - (false match { case true => 7; case false => (-1) })) match { case 0 => ((0 % 0) match { case 0 => 1; case 1 => { val v29: Int = 3; (-2) }; case w18 => y }); case 1 => y; case w134 => y })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeMod[7, 2]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H1[(-1)]] match { case Tuple1[v210] => ((v210 == v210) match { case true => (Tuple1[7] match { case Tuple1[v752] => ((v752 == v752) match { case true => 0 }) }) }) })] match { case Tuple1[0] => (-2); case Tuple1[1] => X; case Tuple1[w800] => X }
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[(Y - (false match { case true => 7; case false => (-1) }))] match { case Tuple1[0] => (Tuple1[SafeMod[0, 0]] match { case Tuple1[0] => 1; case Tuple1[1] => (Tuple1[3] match { case Tuple1[v29] => ((v29 == v29) match { case true => (-2) }) }); case Tuple1[w18] => Y }); case Tuple1[1] => Y; case Tuple1[w134] => Y }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[(Y - (-1))] match { case Tuple1[0] => (Tuple1[SafeMod[0, 0]] match { case Tuple1[0] => 1; case Tuple1[1] => (-2); case Tuple1[w18_1] => Y }); case Tuple1[1] => Y; case Tuple1[w134_2] => Y }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 1]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
