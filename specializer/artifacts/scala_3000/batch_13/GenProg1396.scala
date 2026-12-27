package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1396:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = h2impl(((1 * 0) * y), ((0 < 2) match { case true => 0; case false => h1model(1) }))
  def f2(x: Int, y: Int): Int = { val v884: Int = (((-1) match { case 0 => 0; case 1 => (-1); case w218 => 0 }) - x); { val v576: Int = x; ((-2) % (-1)) } }
  def f3(x: Int, y: Int): Int = (({ val v756: Int = (-2); 3 } - x) match { case 0 => f1({ val v126: Int = 0; (-1) }, (false match { case true => 2; case false => 0 })); case 1 => 3; case w901 => f1(((-1) % 3), ((-1) - 0)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[((1 * 0) * Y), ((0 < 2) match { case true => 0; case false => H1[1] })]
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[((Tuple1[(-1)] match { case Tuple1[0] => 0; case Tuple1[1] => (-1); case Tuple1[w218] => 0 }) - X)] match { case Tuple1[v884] => ((v884 == v884) match { case true => (Tuple1[X] match { case Tuple1[v576] => SafeMod[(-2), (-1)] }) }) }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((Tuple1[(-2)] match { case Tuple1[v756] => ((v756 == v756) match { case true => 3 }) }) - X)] match { case Tuple1[0] => F1[H1, H2, (Tuple1[0] match { case Tuple1[v126] => ((v126 == v126) match { case true => (-1) }) }), (false match { case true => 2; case false => 0 })]; case Tuple1[1] => 3; case Tuple1[w901] => F1[H1, H2, SafeMod[(-1), 3], ((-1) - 0)] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 3
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[4] =:= 3]
