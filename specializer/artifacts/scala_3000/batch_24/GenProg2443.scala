package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2443:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a - h1model(2))) })
  def f1(x: Int, y: Int): Int = ((x match { case 0 => h1model((-2)); case 1 => 0; case w331 => y }) % ((2 - 1) match { case 0 => (0 * 3); case 1 => (true match { case true => 2; case false => (-2) }); case w354 => x }))
  def f2(x: Int, y: Int): Int = ({ val v77: Int = ((-1) * 0); f0(3, 0) } / 1)
  def f3(x: Int, y: Int): Int = ((1 match { case 0 => { val v107: Int = (-2); 2 }; case 1 => 3; case w521 => 0 }) + h1model((true match { case true => 3; case false => 1 })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (A - H1[2])] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[(Tuple1[X] match { case Tuple1[0] => H1[(-2)]; case Tuple1[1] => 0; case Tuple1[w331] => Y }), (Tuple1[(2 - 1)] match { case Tuple1[0] => (0 * 3); case Tuple1[1] => (true match { case true => 2; case false => (-2) }); case Tuple1[w354] => X })]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(Tuple1[((-1) * 0)] match { case Tuple1[v77] => ((v77 == v77) match { case true => F0[H1, 3, 0] }) }), 1]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[1] match { case Tuple1[0] => (Tuple1[(-2)] match { case Tuple1[v107] => ((v107 == v107) match { case true => 2 }) }); case Tuple1[1] => 3; case Tuple1[w521] => 0 }) + H1[(true match { case true => 3; case false => 1 })])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = (3 + H1[3])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 9]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 9]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 9]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 9]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 9]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 9]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 9]
