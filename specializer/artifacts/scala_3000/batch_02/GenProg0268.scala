package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0268:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((false || true) match { case true => (-2); case false => a })) })
  def f1(x: Int, y: Int): Int = f0(7, y)
  def f2(x: Int, y: Int): Int = ((x == (true match { case true => 3; case false => 1 })) match { case true => (x match { case 0 => x; case 1 => x; case w898 => { val v172: Int = 0; 2 } }); case false => ((7 - 0) match { case 0 => (7 match { case 0 => 3; case 1 => 7; case w607 => 1 }); case 1 => 0; case w880 => (2 - (-2)) }) })
  def f3(x: Int, y: Int): Int = f2({ val v418: Int = x; (-1) }, x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((false || true) match { case true => (-2); case false => A })] }
  type F1[X <: Int, Y <: Int] = F0[7, Y]
  type F2[X <: Int, Y <: Int] <: Int = (X == (true match { case true => 3; case false => 1 })) match { case true => (Tuple1[X] match { case Tuple1[0] => X; case Tuple1[1] => X; case Tuple1[w898] => (Tuple1[0] match { case Tuple1[v172] => ((v172 == v172) match { case true => 2 }) }) }); case false => (Tuple1[(7 - 0)] match { case Tuple1[0] => (Tuple1[7] match { case Tuple1[0] => 3; case Tuple1[1] => 7; case Tuple1[w607] => 1 }); case Tuple1[1] => 0; case Tuple1[w880] => (2 - (-2)) }) }
  type F3[X <: Int, Y <: Int] = F2[(Tuple1[X] match { case Tuple1[v418] => (-1) }), X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 4
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 4]
  val closedCheck1 = summon[F3[0, 1] =:= 4]
  val closedCheck2 = summon[F3[2, 1] =:= 4]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 4]
  val rtloCheck1 = summon[Resf3_0[0] =:= 4]
  val rtloCheck2 = summon[Resf3_0[1] =:= 4]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
