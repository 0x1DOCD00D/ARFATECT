package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2540:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 2) })
  def f1(x: Int, y: Int): Int = (((false match { case true => 0; case false => (-2) }) * (false match { case true => (-1); case false => (-2) })) match { case 0 => x; case 1 => ((3 == 0) match { case true => { val v0: Int = (-1); 3 }; case false => 0 }); case w71 => { val v13: Int = (0 match { case 0 => (-2); case 1 => 3; case w246 => 0 }); (false match { case true => 7; case false => (-2) }) } })
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = f2((7 / ((-2) * 7)), ((!false) match { case true => x; case false => f2((-1), 3) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 2] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[((false match { case true => 0; case false => (-2) }) * (false match { case true => (-1); case false => (-2) }))] match { case Tuple1[0] => X; case Tuple1[1] => ((3 == 0) match { case true => (Tuple1[(-1)] match { case Tuple1[v0] => ((v0 == v0) match { case true => 3 }) }); case false => 0 }); case Tuple1[w71] => (Tuple1[(Tuple1[0] match { case Tuple1[0] => (-2); case Tuple1[1] => 3; case Tuple1[w246] => 0 })] match { case Tuple1[v13] => (false match { case true => 7; case false => (-2) }) }) }
  type F2[X <: Int, Y <: Int] = X
  type F3[X <: Int, Y <: Int] = F2[SafeDiv[7, ((-2) * 7)], (![false] match { case true => X; case false => F2[(-1), 3] })]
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
