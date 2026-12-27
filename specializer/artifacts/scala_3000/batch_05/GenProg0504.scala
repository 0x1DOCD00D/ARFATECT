package arfatect.gen.batch05

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0504:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 1) })
  def f1(x: Int, y: Int): Int = ({ val v991: Int = x; v991 } + ({ val v824: Int = 2; 3 } match { case 0 => (true match { case true => 0; case false => 1 }); case 1 => ((-2) match { case 0 => 2; case 1 => 7; case w984 => 0 }); case w362 => { val v503: Int = 0; 0 } }))
  def f2(x: Int, y: Int): Int = h1model((-2))
  def f3(x: Int, y: Int): Int = ({ val v363: Int = 1; (7 / 7) } match { case 0 => (y + h1model(0)); case 1 => { val v490: Int = (0 % (-1)); (-1) }; case w141 => 3 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 1] }
  type F1[X <: Int, Y <: Int] = ((Tuple1[X] match { case Tuple1[v991] => v991 }) + (Tuple1[(Tuple1[2] match { case Tuple1[v824] => ((v824 == v824) match { case true => 3 }) })] match { case Tuple1[0] => (true match { case true => 0; case false => 1 }); case Tuple1[1] => (Tuple1[(-2)] match { case Tuple1[0] => 2; case Tuple1[1] => 7; case Tuple1[w984] => 0 }); case Tuple1[w362] => (Tuple1[0] match { case Tuple1[v503] => ((v503 == v503) match { case true => 0 }) }) }))
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(-2)]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[1] match { case Tuple1[v363] => ((v363 == v363) match { case true => SafeDiv[7, 7] }) })] match { case Tuple1[0] => (Y + H1[0]); case Tuple1[1] => (Tuple1[SafeMod[0, (-1)]] match { case Tuple1[v490] => ((v490 == v490) match { case true => (-1) }) }); case Tuple1[w141] => 3 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-1)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-1)]
