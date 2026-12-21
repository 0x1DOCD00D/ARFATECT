package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2672:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (n match { case 0 => a; case 1 => 0; case w430 => { val v723: Int = (-2); 0 } })) })
  def f1(x: Int, y: Int): Int = (({ val v743: Int = 0; (-1) } + 0) match { case 0 => { val v389: Int = 0; (3 match { case 0 => 0; case 1 => (-2) }) }; case 1 => 7; case w354 => 3 })
  def f2(x: Int, y: Int): Int = h2impl((-1), y)
  def f3(x: Int, y: Int): Int = (2 + ((0 match { case 0 => 2; case 1 => 7; case w539 => 2 }) - (1 * 7)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[N] match { case Tuple1[0] => A; case Tuple1[1] => 0; case Tuple1[w430] => (Tuple1[(-2)] match { case Tuple1[v723] => ((v723 == v723) match { case true => 0 }) }) })] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[((Tuple1[0] match { case Tuple1[v743] => ((v743 == v743) match { case true => (-1) }) }) + 0)] match { case Tuple1[0] => (Tuple1[0] match { case Tuple1[v389] => ((v389 == v389) match { case true => (3 match { case 0 => 0; case 1 => (-2) }) }) }); case Tuple1[1] => 7; case Tuple1[w354] => 3 }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(-1), Y]
  type F3[X <: Int, Y <: Int] = (2 + ((Tuple1[0] match { case Tuple1[0] => 2; case Tuple1[1] => 7; case Tuple1[w539] => 2 }) - (1 * 7)))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-3)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[2, 1] =:= (-3)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-3)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-3)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-3)]
