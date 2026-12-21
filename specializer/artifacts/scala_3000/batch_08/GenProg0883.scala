package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0883:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 match { case 0 => 0; case 1 => 0; case w311 => 3 }) match { case 0 => (7 - 0); case 1 => (-1) })) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = ((((-1) match { case 0 => 7; case 1 => 3; case w930 => 2 }) match { case 0 => (false match { case true => (-1); case false => 3 }); case 1 => (1 match { case 0 => 0; case 1 => 7; case w817 => 0 }); case w630 => y }) / (f0((-1), 0) / { val v890: Int = 3; 1 }))
  def f3(x: Int, y: Int): Int = (y match { case 0 => { val v359: Int = 1; f0((-2), 0) }; case 1 => y; case w495 => w495 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w311] => 3 }) match { case 0 => (7 - 0); case 1 => (-1) })] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] = SafeDiv[(Tuple1[(Tuple1[(-1)] match { case Tuple1[0] => 7; case Tuple1[1] => 3; case Tuple1[w930] => 2 })] match { case Tuple1[0] => (false match { case true => (-1); case false => 3 }); case Tuple1[1] => (Tuple1[1] match { case Tuple1[0] => 0; case Tuple1[1] => 7; case Tuple1[w817] => 0 }); case Tuple1[w630] => Y }), SafeDiv[F0[(-1), 0], (Tuple1[3] match { case Tuple1[v890] => ((v890 == v890) match { case true => 1 }) })]]
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => (Tuple1[1] match { case Tuple1[v359] => ((v359 == v359) match { case true => F0[(-2), 0] }) }); case Tuple1[1] => Y; case Tuple1[w495] => w495 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => 0; case Tuple1[1] => Y; case Tuple1[w495_1] => w495_1 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 1]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
