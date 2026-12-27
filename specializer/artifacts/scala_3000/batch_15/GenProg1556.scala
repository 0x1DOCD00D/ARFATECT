package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1556:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (n match { case 0 => (false match { case true => (-1); case false => 1 }); case 1 => 0 })) })
  def f1(x: Int, y: Int): Int = ((false match { case true => y; case false => (false match { case true => (-2); case false => (-1) }) }) % y)
  def f2(x: Int, y: Int): Int = f0((((-2) + 1) match { case 0 => { val v137: Int = (-1); (-2) }; case 1 => (false match { case true => 3; case false => (-1) }); case w326 => x }), (y / 0))
  def f3(x: Int, y: Int): Int = (h2impl(h2impl(0, (-1)), (true match { case true => 0; case false => (-2) })) match { case 0 => (x match { case 0 => f1((-2), 0); case 1 => 2; case w389 => (false match { case true => 0; case false => 7 }) }); case 1 => 0; case w956 => (y * 2) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (N match { case 0 => (false match { case true => (-1); case false => 1 }); case 1 => 0 })] }
  type F1[X <: Int, Y <: Int] = SafeMod[(false match { case true => Y; case false => (false match { case true => (-2); case false => (-1) }) }), Y]
  type F2[X <: Int, Y <: Int] = F0[(Tuple1[((-2) + 1)] match { case Tuple1[0] => (Tuple1[(-1)] match { case Tuple1[v137] => ((v137 == v137) match { case true => (-2) }) }); case Tuple1[1] => (false match { case true => 3; case false => (-1) }); case Tuple1[w326] => X }), SafeDiv[Y, 0]]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[H2[0, (-1)], (true match { case true => 0; case false => (-2) })]] match { case Tuple1[0] => (Tuple1[X] match { case Tuple1[0] => F1[(-2), 0]; case Tuple1[1] => 2; case Tuple1[w389] => (false match { case true => 0; case false => 7 }) }); case Tuple1[1] => 0; case Tuple1[w956] => (Y * 2) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[H2[0, (-1)], 0]] match { case Tuple1[0] => 7; case Tuple1[1] => 0; case Tuple1[w956_1] => (Y * 2) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 2]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 2]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-4)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 8]
