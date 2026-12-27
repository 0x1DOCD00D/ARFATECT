package arfatect.gen.batch20

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2099:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((7 != 1) match { case true => (1 * 7); case false => h1model(1) })) })
  def f1(x: Int, y: Int): Int = f0(({ val v391: Int = 1; 1 } * (true match { case true => 0; case false => (-2) })), (1 match { case 0 => { val v772: Int = 3; (-1) }; case 1 => (1 + 1) }))
  def f2(x: Int, y: Int): Int = f0(((7 match { case 0 => 0; case 1 => 3; case w929 => 7 }) match { case 0 => h1model(0); case 1 => (7 - 1); case w450 => w450 }), ((3 != 1) match { case true => (1 / 7); case false => ((-2) match { case 0 => 2; case 1 => 2; case w7 => 0 }) }))
  def f3(x: Int, y: Int): Int = ((2 - ((-2) + (-1))) + y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), ((7 != 1) match { case true => (1 * 7); case false => H1[1] })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, ((Tuple1[1] match { case Tuple1[v391] => ((v391 == v391) match { case true => 1 }) }) * (true match { case true => 0; case false => (-2) })), (1 match { case 0 => (Tuple1[3] match { case Tuple1[v772] => ((v772 == v772) match { case true => (-1) }) }); case 1 => (1 + 1) })]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, (Tuple1[(Tuple1[7] match { case Tuple1[0] => 0; case Tuple1[1] => 3; case Tuple1[w929] => 7 })] match { case Tuple1[0] => H1[0]; case Tuple1[1] => (7 - 1); case Tuple1[w450] => w450 }), ((3 != 1) match { case true => SafeDiv[1, 7]; case false => (Tuple1[(-2)] match { case Tuple1[0] => 2; case Tuple1[1] => 2; case Tuple1[w7] => 0 }) })]
  type F3[X <: Int, Y <: Int] = ((2 - ((-2) + (-1))) + Y)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (5 + Y)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 6]
  val closedCheck1 = summon[F3[0, 1] =:= 6]
  val closedCheck2 = summon[F3[2, 1] =:= 6]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[0] =:= 5]
  val rtloCheck2 = summon[Resf3_0[1] =:= 6]
  val rtloCheck3 = summon[Resf3_0[4] =:= 9]
