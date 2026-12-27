package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2889:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v389: Int = (2 match { case 0 => 2; case 1 => (-2); case w50 => (-1) }); (false match { case true => 0; case false => (-1) }) }) })
  def f1(x: Int, y: Int): Int = (y + ((-1) + (-1)))
  def f2(x: Int, y: Int): Int = ((!(2 == 1)) match { case true => x; case false => h2impl(y, (-2)) })
  def f3(x: Int, y: Int): Int = h2impl((((-2) == 3) match { case true => { val v467: Int = (-2); 0 }; case false => { val v979: Int = (-2); 3 } }), x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(Tuple1[2] match { case Tuple1[0] => 2; case Tuple1[1] => (-2); case Tuple1[w50] => (-1) })] match { case Tuple1[v389] => (false match { case true => 0; case false => (-1) }) })] }
  type F1[X <: Int, Y <: Int] = (Y + ((-1) + (-1)))
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![(2 == 1)] match { case true => X; case false => H2[Y, (-2)] }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(((-2) == 3) match { case true => (Tuple1[(-2)] match { case Tuple1[v467] => ((v467 == v467) match { case true => 0 }) }); case false => (Tuple1[(-2)] match { case Tuple1[v979] => ((v979 == v979) match { case true => 3 }) }) }), X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[3, 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 10]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 9]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 7]
