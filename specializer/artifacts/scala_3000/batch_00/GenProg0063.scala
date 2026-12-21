package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0063:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 2) })
  def f1(x: Int, y: Int): Int = f0(((3 == 0) match { case true => h1model(1); case false => y }), ((3 match { case 0 => 2; case 1 => 0 }) match { case 0 => { val v806: Int = (-2); 2 }; case 1 => x; case w397 => 0 }))
  def f2(x: Int, y: Int): Int = { val v665: Int = ((3 == (-1)) match { case true => (false match { case true => (-1); case false => 7 }); case false => y }); ((3 < 2) match { case true => (false match { case true => (-1); case false => 0 }); case false => (0 / 0) }) }
  def f3(x: Int, y: Int): Int = { val v339: Int = y; v339 }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 2] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[((3 == 0) match { case true => H1[1]; case false => Y }), (Tuple1[(3 match { case 0 => 2; case 1 => 0 })] match { case Tuple1[0] => (Tuple1[(-2)] match { case Tuple1[v806] => ((v806 == v806) match { case true => 2 }) }); case Tuple1[1] => X; case Tuple1[w397] => 0 })]
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[((3 == (-1)) match { case true => (false match { case true => (-1); case false => 7 }); case false => Y })] match { case Tuple1[v665] => ((3 < 2) match { case true => (false match { case true => (-1); case false => 0 }); case false => SafeDiv[0, 0] }) }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[v339] => v339 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Y
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 1]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
