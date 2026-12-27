package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2896:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v26: Int = ((-1) match { case 0 => (-2); case 1 => 0; case w152 => 0 }); n }) })
  def f1(x: Int, y: Int): Int = f0((((-2) != 7) match { case true => (false match { case true => 3; case false => 7 }); case false => y }), ((0 match { case 0 => 0; case 1 => 2; case w387 => 0 }) match { case 0 => (2 + 0); case 1 => 7; case w97 => x }))
  def f2(x: Int, y: Int): Int = ((!((-1) < (-1))) match { case true => y; case false => x })
  def f3(x: Int, y: Int): Int = h1model(y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(Tuple1[(-1)] match { case Tuple1[0] => (-2); case Tuple1[1] => 0; case Tuple1[w152] => 0 })] match { case Tuple1[v26] => N })] }
  type F1[X <: Int, Y <: Int] = F0[(((-2) != 7) match { case true => (false match { case true => 3; case false => 7 }); case false => Y }), (Tuple1[(Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => 2; case Tuple1[w387] => 0 })] match { case Tuple1[0] => (2 + 0); case Tuple1[1] => 7; case Tuple1[w97] => X })]
  type F2[X <: Int, Y <: Int] <: Int = ![((-1) < (-1))] match { case true => Y; case false => X }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[Y]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[Y]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-2)]
