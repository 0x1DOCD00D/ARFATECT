package arfatect.gen.batch23

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2344:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ({ val v909: Int = 1; 7 } - 0)) })
  def f1(x: Int, y: Int): Int = f0(y, ((1 % (-2)) / (-1)))
  def f2(x: Int, y: Int): Int = h1model((((-2) <= 3) match { case true => 0; case false => (3 / 7) }))
  def f3(x: Int, y: Int): Int = (2 match { case 0 => y; case 1 => h2impl((true match { case true => 1; case false => 1 }), { val v20: Int = 1; 3 }); case w185 => f2(0, f2((-1), (-2))) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((Tuple1[1] match { case Tuple1[v909] => ((v909 == v909) match { case true => 7 }) }) - 0)] }
  type F1[X <: Int, Y <: Int] = F0[Y, SafeDiv[SafeMod[1, (-2)], (-1)]]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(((-2) <= 3) match { case true => 0; case false => SafeDiv[3, 7] })]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[2] match { case Tuple1[0] => Y; case Tuple1[1] => H2[(true match { case true => 1; case false => 1 }), (Tuple1[1] match { case Tuple1[v20] => ((v20 == v20) match { case true => 3 }) })]; case Tuple1[w185] => F2[H1, 0, F2[H1, (-1), (-2)]] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[0]] match { case Tuple1[y_1] => ((y_1 == y_1) match { case true => H1[0] }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-3)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-3)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-3)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-3)]
