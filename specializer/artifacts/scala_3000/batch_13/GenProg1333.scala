package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1333:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((false match { case true => 0; case false => (-2) }) * 0)) })
  def f1(x: Int, y: Int): Int = (((0 % (-1)) < 0) match { case true => x; case false => (0 match { case 0 => (1 - 0); case 1 => (true match { case true => (-1); case false => 2 }); case w826 => h1model((-2)) }) })
  def f2(x: Int, y: Int): Int = { val v11: Int = (x + y); { val v915: Int = (0 - 7); v11 } }
  def f3(x: Int, y: Int): Int = { val v188: Int = { val v38: Int = (true match { case true => 0; case false => (-1) }); (true match { case true => (-2); case false => (-1) }) }; h1model((0 match { case 0 => 0; case 1 => 0; case w515 => (-2) })) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((false match { case true => 0; case false => (-2) }) * 0)] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (SafeMod[0, (-1)] < 0) match { case true => X; case false => (Tuple1[0] match { case Tuple1[0] => (1 - 0); case Tuple1[1] => (true match { case true => (-1); case false => 2 }); case Tuple1[w826] => H1[(-2)] }) }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(X + Y)] match { case Tuple1[v11] => ((v11 == v11) match { case true => (Tuple1[(0 - 7)] match { case Tuple1[v915] => ((v915 == v915) match { case true => v11 }) }) }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(true match { case true => 0; case false => (-1) })] match { case Tuple1[v38] => (true match { case true => (-2); case false => (-1) }) })] match { case Tuple1[v188] => H1[(Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w515] => (-2) })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-3)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-3)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-3)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-3)]
