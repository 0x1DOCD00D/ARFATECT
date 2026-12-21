package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0462:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 + 7) match { case 0 => (3 + (-2)); case 1 => (0 match { case 0 => (-2); case 1 => 3 }); case w336 => (7 % 0) })) })
  def f1(x: Int, y: Int): Int = (y match { case 0 => (x match { case 0 => (false match { case true => 0; case false => 7 }); case 1 => { val v236: Int = (-2); (-2) }; case w771 => (3 / 0) }); case 1 => f0(h1model((-2)), (-1)); case w426 => y })
  def f2(x: Int, y: Int): Int = h1model(((3 <= 0) match { case true => y; case false => x }))
  def f3(x: Int, y: Int): Int = ((!false) match { case true => f2((false match { case true => 3; case false => (-1) }), (0 / 2)); case false => h1model(y) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(0 + 7)] match { case Tuple1[0] => (3 + (-2)); case Tuple1[1] => (0 match { case 0 => (-2); case 1 => 3 }); case Tuple1[w336] => SafeMod[7, 0] })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => (Tuple1[X] match { case Tuple1[0] => (false match { case true => 0; case false => 7 }); case Tuple1[1] => (Tuple1[(-2)] match { case Tuple1[v236] => ((v236 == v236) match { case true => (-2) }) }); case Tuple1[w771] => SafeDiv[3, 0] }); case Tuple1[1] => F0[H1[(-2)], (-1)]; case Tuple1[w426] => Y }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[((3 <= 0) match { case true => Y; case false => X })]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![false] match { case true => F2[H1, (false match { case true => 3; case false => (-1) }), SafeDiv[0, 2]]; case false => H1[Y] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[(-1)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-2)]
