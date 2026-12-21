package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0183:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (0 - (0 + 2))) })
  def f1(x: Int, y: Int): Int = { val v791: Int = x; { val v845: Int = { val v564: Int = 3; 0 }; x } }
  def f2(x: Int, y: Int): Int = (((0 == 3) match { case true => f1((-1), 3); case false => (2 / 0) }) match { case 0 => { val v632: Int = y; h2impl(7, 0) }; case 1 => f1((false match { case true => 3; case false => 0 }), h1model((-2))); case w449 => ((0 != 2) match { case true => h2impl(1, 7); case false => { val v245: Int = (-1); 1 } }) })
  def f3(x: Int, y: Int): Int = ((((-2) + 1) == h2impl(1, (-2))) match { case true => x; case false => 2 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (0 - (0 + 2))] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[v791] => (Tuple1[(Tuple1[3] match { case Tuple1[v564] => ((v564 == v564) match { case true => 0 }) })] match { case Tuple1[v845] => X }) }
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((0 == 3) match { case true => F1[(-1), 3]; case false => SafeDiv[2, 0] })] match { case Tuple1[0] => (Tuple1[Y] match { case Tuple1[v632] => H2[7, 0] }); case Tuple1[1] => F1[(false match { case true => 3; case false => 0 }), H1[(-2)]]; case Tuple1[w449] => ((0 != 2) match { case true => H2[1, 7]; case false => (Tuple1[(-1)] match { case Tuple1[v245] => ((v245 == v245) match { case true => 1 }) }) }) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (((-2) + 1) == H2[1, (-2)]) match { case true => X; case false => 2 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = ((-1) == H2[1, (-2)]) match { case true => 2; case false => 2 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 2]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 2]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 2]
