package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0767:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v805: Int = h1model(0); v805 }) })
  def f1(x: Int, y: Int): Int = { val v0: Int = (y / y); x }
  def f2(x: Int, y: Int): Int = ((true match { case true => 0; case false => { val v492: Int = 7; 0 } }) match { case 0 => f1(y, (1 + 7)); case 1 => ({ val v77: Int = 1; 7 } * (0 / (-2))) })
  def f3(x: Int, y: Int): Int = (((-2) != ((-1) + (-1))) match { case true => ((-2) match { case 0 => y; case 1 => (true match { case true => 1; case false => 0 }); case w516 => (true match { case true => 7; case false => (-2) }) }); case false => 3 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[H1[0]] match { case Tuple1[v805] => ((v805 == v805) match { case true => v805 }) })] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[Y, Y]] match { case Tuple1[v0] => ((v0 == v0) match { case true => X }) }
  type F2[X <: Int, Y <: Int] <: Int = (true match { case true => 0; case false => (Tuple1[7] match { case Tuple1[v492] => ((v492 == v492) match { case true => 0 }) }) }) match { case 0 => F1[Y, (1 + 7)]; case 1 => ((Tuple1[1] match { case Tuple1[v77] => ((v77 == v77) match { case true => 7 }) }) * SafeDiv[0, (-2)]) }
  type F3[X <: Int, Y <: Int] <: Int = ((-2) != ((-1) + (-1))) match { case true => (Tuple1[(-2)] match { case Tuple1[0] => Y; case Tuple1[1] => (true match { case true => 1; case false => 0 }); case Tuple1[w516] => (true match { case true => 7; case false => (-2) }) }); case false => 3 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 3
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 3]
  val closedCheck1 = summon[F3[0, 1] =:= 3]
  val closedCheck2 = summon[F3[2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[4] =:= 3]
