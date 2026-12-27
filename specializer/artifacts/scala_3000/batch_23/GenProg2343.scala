package arfatect.gen.batch23

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2343:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = (h1model({ val v902: Int = 7; 7 }) % 3)
  def f2(x: Int, y: Int): Int = h2impl(h2impl(f0(0, 0), x), h1model({ val v375: Int = 0; (-2) }))
  def f3(x: Int, y: Int): Int = (y match { case 0 => (x * (0 % 2)); case 1 => { val v260: Int = (true match { case true => (-1); case false => 3 }); 1 }; case w139 => y })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[H1[(Tuple1[7] match { case Tuple1[v902] => ((v902 == v902) match { case true => 7 }) })], 3]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[H2[F0[0, 0], X], H1[(Tuple1[0] match { case Tuple1[v375] => ((v375 == v375) match { case true => (-2) }) })]]
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => (X * SafeMod[0, 2]); case Tuple1[1] => (Tuple1[(true match { case true => (-1); case false => 3 })] match { case Tuple1[v260] => 1 }); case Tuple1[w139] => Y }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => 0; case Tuple1[1] => 1; case Tuple1[w139_1] => Y }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 1]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
