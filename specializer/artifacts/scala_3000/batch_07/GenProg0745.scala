package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0745:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((-2) match { case 0 => (-2); case 1 => { val v560: Int = 0; (-1) }; case w9 => (false match { case true => 7; case false => 7 }) })) })
  def f1(x: Int, y: Int): Int = (f0((false match { case true => 3; case false => 7 }), { val v621: Int = 2; 1 }) match { case 0 => ((0 <= (-2)) match { case true => h1model(7); case false => y }); case 1 => (y * f0(2, (-1))); case w889 => ((2 == 7) match { case true => ((-1) match { case 0 => (-2); case 1 => (-1); case w193 => (-1) }); case false => f0(0, 3) }) })
  def f2(x: Int, y: Int): Int = f0(f0(((-2) / 0), (false match { case true => 7; case false => 0 })), y)
  def f3(x: Int, y: Int): Int = (-2)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(-2)] match { case Tuple1[0] => (-2); case Tuple1[1] => (Tuple1[0] match { case Tuple1[v560] => ((v560 == v560) match { case true => (-1) }) }); case Tuple1[w9] => (false match { case true => 7; case false => 7 }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F0[(false match { case true => 3; case false => 7 }), (Tuple1[2] match { case Tuple1[v621] => ((v621 == v621) match { case true => 1 }) })]] match { case Tuple1[0] => ((0 <= (-2)) match { case true => H1[7]; case false => Y }); case Tuple1[1] => (Y * F0[2, (-1)]); case Tuple1[w889] => ((2 == 7) match { case true => (Tuple1[(-1)] match { case Tuple1[0] => (-2); case Tuple1[1] => (-1); case Tuple1[w193] => (-1) }); case false => F0[0, 3] }) }
  type F2[X <: Int, Y <: Int] = F0[F0[SafeDiv[(-2), 0], (false match { case true => 7; case false => 0 })], Y]
  type F3[X <: Int, Y <: Int] = (-2)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-2)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-2)]
