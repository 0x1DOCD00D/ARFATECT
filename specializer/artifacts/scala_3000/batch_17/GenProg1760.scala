package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1760:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 3) })
  def f1(x: Int, y: Int): Int = (false match { case true => h2impl({ val v232: Int = (-2); 0 }, (true match { case true => 1; case false => (-1) })); case false => x })
  def f2(x: Int, y: Int): Int = f0(((true match { case true => 7; case false => 3 }) + (true match { case true => (-1); case false => (-1) })), { val v43: Int = 0; (3 match { case 0 => 1; case 1 => (-1); case w363 => 1 }) })
  def f3(x: Int, y: Int): Int = (2 + h1model({ val v762: Int = 0; 0 }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 3] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = false match { case true => H2[(Tuple1[(-2)] match { case Tuple1[v232] => ((v232 == v232) match { case true => 0 }) }), (true match { case true => 1; case false => (-1) })]; case false => X }
  type F2[X <: Int, Y <: Int] = F0[((true match { case true => 7; case false => 3 }) + (true match { case true => (-1); case false => (-1) })), (Tuple1[0] match { case Tuple1[v43] => ((v43 == v43) match { case true => (Tuple1[3] match { case Tuple1[0] => 1; case Tuple1[1] => (-1); case Tuple1[w363] => 1 }) }) })]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (2 + H1[(Tuple1[0] match { case Tuple1[v762] => ((v762 == v762) match { case true => 0 }) })])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = (2 + H1[0])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-1)]
