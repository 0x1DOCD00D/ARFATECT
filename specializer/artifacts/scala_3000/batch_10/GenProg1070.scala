package arfatect.gen.batch10

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1070:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = (({ val v858: Int = 2; 1 } match { case 0 => ((-1) match { case 0 => (-2); case 1 => (-2); case w385 => (-2) }); case 1 => x; case w764 => { val v744: Int = (-1); (-2) } }) * ({ val v126: Int = 2; 0 } match { case 0 => x; case 1 => (true match { case true => 3; case false => 1 }); case w529 => { val v612: Int = 3; 0 } }))
  def f2(x: Int, y: Int): Int = (false match { case true => (0 match { case 0 => y; case 1 => (2 % 1) }); case false => { val v847: Int = x; 7 } })
  def f3(x: Int, y: Int): Int = ({ val v644: Int = y; ((-1) match { case 0 => 3; case 1 => 7; case w753 => 0 }) } * y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] = ((Tuple1[(Tuple1[2] match { case Tuple1[v858] => ((v858 == v858) match { case true => 1 }) })] match { case Tuple1[0] => (Tuple1[(-1)] match { case Tuple1[0] => (-2); case Tuple1[1] => (-2); case Tuple1[w385] => (-2) }); case Tuple1[1] => X; case Tuple1[w764] => (Tuple1[(-1)] match { case Tuple1[v744] => ((v744 == v744) match { case true => (-2) }) }) }) * (Tuple1[(Tuple1[2] match { case Tuple1[v126] => ((v126 == v126) match { case true => 0 }) })] match { case Tuple1[0] => X; case Tuple1[1] => (true match { case true => 3; case false => 1 }); case Tuple1[w529] => (Tuple1[3] match { case Tuple1[v612] => ((v612 == v612) match { case true => 0 }) }) }))
  type F2[X <: Int, Y <: Int] <: Int = false match { case true => (0 match { case 0 => Y; case 1 => SafeMod[2, 1] }); case false => (Tuple1[X] match { case Tuple1[v847] => 7 }) }
  type F3[X <: Int, Y <: Int] = ((Tuple1[Y] match { case Tuple1[v644] => (Tuple1[(-1)] match { case Tuple1[0] => 3; case Tuple1[1] => 7; case Tuple1[w753] => 0 }) }) * Y)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (0 * Y)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
