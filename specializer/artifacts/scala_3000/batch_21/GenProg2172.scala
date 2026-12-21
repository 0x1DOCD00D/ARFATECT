package arfatect.gen.batch21

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2172:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (true match { case true => (-2); case false => (7 + 0) })) })
  def f1(x: Int, y: Int): Int = (h1model({ val v159: Int = (-1); (-2) }) match { case 0 => y; case 1 => ((false match { case true => 1; case false => 1 }) match { case 0 => y; case 1 => x; case w671 => x }) })
  def f2(x: Int, y: Int): Int = h1model(y)
  def f3(x: Int, y: Int): Int = (((false match { case true => 1; case false => 0 }) + 1) match { case 0 => (f0((-1), (-1)) match { case 0 => h2impl(0, (-1)); case 1 => y }); case 1 => ((3 + 3) - f2(0, 0)); case w499 => ((true || true) match { case true => h1model((-2)); case false => x }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (true match { case true => (-2); case false => (7 + 0) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = H1[(Tuple1[(-1)] match { case Tuple1[v159] => ((v159 == v159) match { case true => (-2) }) })] match { case 0 => Y; case 1 => (Tuple1[(false match { case true => 1; case false => 1 })] match { case Tuple1[0] => Y; case Tuple1[1] => X; case Tuple1[w671] => X }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[Y]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((false match { case true => 1; case false => 0 }) + 1)] match { case Tuple1[0] => (F0[(-1), (-1)] match { case 0 => H2[0, (-1)]; case 1 => Y }); case Tuple1[1] => ((3 + 3) - F2[H1, 0, 0]); case Tuple1[w499] => ((true || true) match { case true => H1[(-2)]; case false => X }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = (6 - H1[0])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 9]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 9]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 9]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 9]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 9]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 9]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 9]
