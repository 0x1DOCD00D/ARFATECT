package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0831:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a match { case 0 => h2impl(2, (-1)); case 1 => (false match { case true => 2; case false => 3 }) })) })
  def f1(x: Int, y: Int): Int = h2impl(7, { val v203: Int = ((-1) * (-2)); { val v681: Int = (-2); 0 } })
  def f2(x: Int, y: Int): Int = { val v662: Int = 1; (((-2) < 2) match { case true => (true match { case true => (-1); case false => 3 }); case false => x }) }
  def f3(x: Int, y: Int): Int = ((!(!false)) match { case true => ((0 - 7) % { val v299: Int = 0; 7 }); case false => h2impl((-2), h1model(0)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), (A match { case 0 => H2[2, (-1)]; case 1 => (false match { case true => 2; case false => 3 }) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[7, (Tuple1[((-1) * (-2))] match { case Tuple1[v203] => ((v203 == v203) match { case true => (Tuple1[(-2)] match { case Tuple1[v681] => ((v681 == v681) match { case true => 0 }) }) }) })]
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[1] match { case Tuple1[v662] => ((v662 == v662) match { case true => (((-2) < 2) match { case true => (true match { case true => (-1); case false => 3 }); case false => X }) }) }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![![false]] match { case true => SafeMod[(0 - 7), (Tuple1[0] match { case Tuple1[v299] => ((v299 == v299) match { case true => 7 }) })]; case false => H2[(-2), H1[0]] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[(-2), H1[0]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-3)]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= (-3)]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= (-3)]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= (-3)]
