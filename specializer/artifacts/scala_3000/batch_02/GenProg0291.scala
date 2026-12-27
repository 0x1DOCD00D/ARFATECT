package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0291:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v521: Int = a; n }) })
  def f1(x: Int, y: Int): Int = { val v372: Int = { val v625: Int = h2impl(2, 3); f0(3, 7) }; x }
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = (f2((true match { case true => 0; case false => 3 }), h1model(2)) + { val v521: Int = 0; (false match { case true => 7; case false => (-2) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[A] match { case Tuple1[v521] => N })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H2[2, 3]] match { case Tuple1[v625] => ((v625 == v625) match { case true => F0[3, 7] }) })] match { case Tuple1[v372] => X }
  type F2[X <: Int, Y <: Int] = X
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (F2[(true match { case true => 0; case false => 3 }), H1[2]] + (Tuple1[0] match { case Tuple1[v521] => ((v521 == v521) match { case true => (false match { case true => 7; case false => (-2) }) }) }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = ((Tuple1[H1[2]] match { case Tuple1[y_1] => ((y_1 == y_1) match { case true => 0 }) }) + (-2))
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-2)]
