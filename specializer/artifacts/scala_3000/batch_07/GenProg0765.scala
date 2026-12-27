package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0765:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (n match { case 0 => { val v467: Int = 2; 0 }; case 1 => n; case w383 => w383 })) })
  def f1(x: Int, y: Int): Int = ({ val v420: Int = x; ((-2) / 0) } match { case 0 => ((0 match { case 0 => 0; case 1 => 3; case w735 => 2 }) match { case 0 => (3 match { case 0 => 0; case 1 => 7; case w167 => 0 }); case 1 => (0 - 3); case w294 => 0 }); case 1 => { val v452: Int = f0(0, 3); x } })
  def f2(x: Int, y: Int): Int = (-2)
  def f3(x: Int, y: Int): Int = (true match { case true => ((3 < 0) match { case true => (-1); case false => x }); case false => y })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[N] match { case Tuple1[0] => (Tuple1[2] match { case Tuple1[v467] => ((v467 == v467) match { case true => 0 }) }); case Tuple1[1] => N; case Tuple1[w383] => w383 })] }
  type F1[X <: Int, Y <: Int] <: Int = (Tuple1[X] match { case Tuple1[v420] => SafeDiv[(-2), 0] }) match { case 0 => (Tuple1[(Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => 3; case Tuple1[w735] => 2 })] match { case Tuple1[0] => (Tuple1[3] match { case Tuple1[0] => 0; case Tuple1[1] => 7; case Tuple1[w167] => 0 }); case Tuple1[1] => (0 - 3); case Tuple1[w294] => 0 }); case 1 => (Tuple1[F0[0, 3]] match { case Tuple1[v452] => ((v452 == v452) match { case true => X }) }) }
  type F2[X <: Int, Y <: Int] = (-2)
  type F3[X <: Int, Y <: Int] <: Int = true match { case true => ((3 < 0) match { case true => (-1); case false => X }); case false => Y }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
