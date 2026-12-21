package arfatect.gen.batch27

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2701:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v434: Int = (0 / 7); 7 }) })
  def f1(x: Int, y: Int): Int = f0(y, (h2impl(3, (-1)) + (7 / (-2))))
  def f2(x: Int, y: Int): Int = (x + (f1(7, 1) / 3))
  def f3(x: Int, y: Int): Int = f0({ val v935: Int = f1(0, 0); v935 }, x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[SafeDiv[0, 7]] match { case Tuple1[v434] => ((v434 == v434) match { case true => 7 }) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[Y, (H2[3, (-1)] + SafeDiv[7, (-2)])]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (X + SafeDiv[F1[H2, 7, 1], 3])
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[(Tuple1[F1[H2, 0, 0]] match { case Tuple1[v935] => ((v935 == v935) match { case true => v935 }) }), X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(Tuple1[(H2[3, (-1)] + (-3))] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => a_1 }) })] match { case Tuple1[v935_2] => v935_2 })] match { case Tuple1[n_3] => ((n_3 <= 0) match { case true => 2; case false => Resf0_0[(n_3 - 1)] }) }
  type Resf0_0[N <: Int] <: Int = (N <= 0) match { case true => 7; case false => Resf0_0[(N - 1)] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 7]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 7]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 7]
