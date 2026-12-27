package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1563:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v44: Int = (1 / (-2)); h2impl(0, 3) }) })
  def f1(x: Int, y: Int): Int = ((((-2) - 1) - y) % (h1model(2) / { val v586: Int = 3; (-1) }))
  def f2(x: Int, y: Int): Int = ({ val v569: Int = (1 - (-2)); (false match { case true => 0; case false => 1 }) } + f0((false match { case true => (-2); case false => 2 }), (0 % (-2))))
  def f3(x: Int, y: Int): Int = x

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), (Tuple1[SafeDiv[1, (-2)]] match { case Tuple1[v44] => ((v44 == v44) match { case true => H2[0, 3] }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[(((-2) - 1) - Y), SafeDiv[H1[2], (Tuple1[3] match { case Tuple1[v586] => ((v586 == v586) match { case true => (-1) }) })]]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[(1 - (-2))] match { case Tuple1[v569] => ((v569 == v569) match { case true => (false match { case true => 0; case false => 1 }) }) }) + F0[H2, (false match { case true => (-2); case false => 2 }), SafeMod[0, (-2)]])
  type F3[X <: Int, Y <: Int] = X
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
