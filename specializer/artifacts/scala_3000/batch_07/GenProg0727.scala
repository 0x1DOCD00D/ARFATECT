package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0727:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((true match { case true => 1; case false => 1 }) match { case 0 => (true match { case true => 2; case false => 3 }); case 1 => a; case w257 => (3 match { case 0 => (-2); case 1 => (-1); case w564 => (-2) }) })) })
  def f1(x: Int, y: Int): Int = { val v569: Int = 1; 2 }
  def f2(x: Int, y: Int): Int = f0(h1model(f0(7, 0)), h1model(y))
  def f3(x: Int, y: Int): Int = (((3 - 1) <= (2 % (-1))) match { case true => h1model(f2(3, 1)); case false => ((-2) * (false match { case true => (-2); case false => (-2) })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(true match { case true => 1; case false => 1 })] match { case Tuple1[0] => (true match { case true => 2; case false => 3 }); case Tuple1[1] => A; case Tuple1[w257] => (Tuple1[3] match { case Tuple1[0] => (-2); case Tuple1[1] => (-1); case Tuple1[w564] => (-2) }) })] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[1] match { case Tuple1[v569] => ((v569 == v569) match { case true => 2 }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1[F0[7, 0]], H1[Y]]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((3 - 1) <= SafeMod[2, (-1)]) match { case true => H1[F2[H1, 3, 1]]; case false => ((-2) * (false match { case true => (-2); case false => (-2) })) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 4
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 4]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 4]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 4]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 4]
  val rtloCheck1 = summon[Resf3_0[0] =:= 4]
  val rtloCheck2 = summon[Resf3_0[1] =:= 4]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
