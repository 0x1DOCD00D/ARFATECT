package arfatect.gen.batch09

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0936:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v741: Int = h2impl(1, 3); h1model(3) }) })
  def f1(x: Int, y: Int): Int = ((0 match { case 0 => (-1); case 1 => x }) * (0 + y))
  def f2(x: Int, y: Int): Int = f1(x, y)
  def f3(x: Int, y: Int): Int = (((0 match { case 0 => 1; case 1 => 3 }) == 3) match { case true => { val v646: Int = (false match { case true => 0; case false => 3 }); f1(2, (-2)) }; case false => h2impl(y, (true match { case true => (-2); case false => 0 })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, H2, (N - 1), (Tuple1[H2[1, 3]] match { case Tuple1[v741] => ((v741 == v741) match { case true => H1[3] }) })] }
  type F1[X <: Int, Y <: Int] = ((0 match { case 0 => (-1); case 1 => X }) * (0 + Y))
  type F2[X <: Int, Y <: Int] = F1[X, Y]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((0 match { case 0 => 1; case 1 => 3 }) == 3) match { case true => (Tuple1[(false match { case true => 0; case false => 3 })] match { case Tuple1[v646] => F1[2, (-2)] }); case false => H2[Y, (true match { case true => (-2); case false => 0 })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[Y, (-2)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 5]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 5]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 5]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-4)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 5]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 14]
