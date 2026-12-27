package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1166:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 == 3) match { case true => (false match { case true => (-1); case false => (-2) }); case false => a })) })
  def f1(x: Int, y: Int): Int = { val v958: Int = ((7 == 1) match { case true => (true match { case true => 7; case false => 0 }); case false => (0 match { case 0 => 7; case 1 => (-2) }) }); y }
  def f2(x: Int, y: Int): Int = ((y < (true match { case true => 7; case false => 2 })) match { case true => y; case false => ((0 != 0) match { case true => (1 % 7); case false => x }) })
  def f3(x: Int, y: Int): Int = ((!(false || false)) match { case true => ({ val v458: Int = (-1); 0 } * f2(0, (-1))); case false => ((2 != (-2)) match { case true => f2(2, 3); case false => y }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((0 == 3) match { case true => (false match { case true => (-1); case false => (-2) }); case false => A })] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[((7 == 1) match { case true => (true match { case true => 7; case false => 0 }); case false => (0 match { case 0 => 7; case 1 => (-2) }) })] match { case Tuple1[v958] => Y }
  type F2[X <: Int, Y <: Int] <: Int = (Y < (true match { case true => 7; case false => 2 })) match { case true => Y; case false => ((0 != 0) match { case true => SafeMod[1, 7]; case false => X }) }
  type F3[X <: Int, Y <: Int] <: Int = ![(false || false)] match { case true => ((Tuple1[(-1)] match { case Tuple1[v458] => ((v458 == v458) match { case true => 0 }) }) * F2[0, (-1)]); case false => ((2 != (-2)) match { case true => F2[2, 3]; case false => Y }) }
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
