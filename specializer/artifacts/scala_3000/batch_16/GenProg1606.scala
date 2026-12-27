package arfatect.gen.batch16

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1606:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 0) })
  def f1(x: Int, y: Int): Int = (((7 < 3) match { case true => f0((-2), (-1)); case false => 7 }) * ((7 match { case 0 => 2; case 1 => 0; case w349 => (-2) }) + 7))
  def f2(x: Int, y: Int): Int = ((f1(0, 7) <= 7) match { case true => { val v920: Int = f0((-2), 2); h1model(2) }; case false => ({ val v471: Int = 7; 7 } match { case 0 => y; case 1 => { val v70: Int = 0; 7 } }) })
  def f3(x: Int, y: Int): Int = (true match { case true => { val v764: Int = (0 match { case 0 => 3; case 1 => 0; case w375 => 2 }); { val v761: Int = 1; 0 } }; case false => { val v118: Int = 0; 3 } })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 0] }
  type F1[X <: Int, Y <: Int] = (((7 < 3) match { case true => F0[(-2), (-1)]; case false => 7 }) * ((Tuple1[7] match { case Tuple1[0] => 2; case Tuple1[1] => 0; case Tuple1[w349] => (-2) }) + 7))
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (F1[0, 7] <= 7) match { case true => (Tuple1[F0[(-2), 2]] match { case Tuple1[v920] => ((v920 == v920) match { case true => H1[2] }) }); case false => ((Tuple1[7] match { case Tuple1[v471] => ((v471 == v471) match { case true => 7 }) }) match { case 0 => Y; case 1 => (Tuple1[0] match { case Tuple1[v70] => ((v70 == v70) match { case true => 7 }) }) }) }
  type F3[X <: Int, Y <: Int] <: Int = true match { case true => (Tuple1[(Tuple1[0] match { case Tuple1[0] => 3; case Tuple1[1] => 0; case Tuple1[w375] => 2 })] match { case Tuple1[v764] => (Tuple1[1] match { case Tuple1[v761] => ((v761 == v761) match { case true => 0 }) }) }); case false => (Tuple1[0] match { case Tuple1[v118] => ((v118 == v118) match { case true => 3 }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
