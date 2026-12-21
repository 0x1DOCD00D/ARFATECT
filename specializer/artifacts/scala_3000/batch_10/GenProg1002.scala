package arfatect.gen.batch10

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1002:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((!false) match { case true => { val v396: Int = (-1); 3 }; case false => (2 % 7) })) })
  def f1(x: Int, y: Int): Int = ((f0(0, 0) != (-2)) match { case true => (7 / 0); case false => f0((1 match { case 0 => (-2); case 1 => 0; case w804 => (-2) }), h1model(0)) })
  def f2(x: Int, y: Int): Int = 3
  def f3(x: Int, y: Int): Int = (x % ({ val v437: Int = 0; (-1) } * x))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (![false] match { case true => (Tuple1[(-1)] match { case Tuple1[v396] => ((v396 == v396) match { case true => 3 }) }); case false => SafeMod[2, 7] })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (F0[0, 0] != (-2)) match { case true => SafeDiv[7, 0]; case false => F0[(Tuple1[1] match { case Tuple1[0] => (-2); case Tuple1[1] => 0; case Tuple1[w804] => (-2) }), H1[0]] }
  type F2[X <: Int, Y <: Int] = 3
  type F3[X <: Int, Y <: Int] = SafeMod[X, ((Tuple1[0] match { case Tuple1[v437] => ((v437 == v437) match { case true => (-1) }) }) * X)]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
