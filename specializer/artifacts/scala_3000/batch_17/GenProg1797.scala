package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1797:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 7) })
  def f1(x: Int, y: Int): Int = ({ val v132: Int = (true match { case true => 3; case false => (-2) }); (true match { case true => 2; case false => 7 }) } match { case 0 => { val v788: Int = x; h2impl(1, 0) }; case 1 => x; case w779 => f0((0 * 0), { val v361: Int = 2; 2 }) })
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = (x - { val v823: Int = (2 + (-2)); v823 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 7] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(true match { case true => 3; case false => (-2) })] match { case Tuple1[v132] => (true match { case true => 2; case false => 7 }) })] match { case Tuple1[0] => (Tuple1[X] match { case Tuple1[v788] => H2[1, 0] }); case Tuple1[1] => X; case Tuple1[w779] => F0[(0 * 0), (Tuple1[2] match { case Tuple1[v361] => ((v361 == v361) match { case true => 2 }) })] }
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] = (X - (Tuple1[(2 + (-2))] match { case Tuple1[v823] => ((v823 == v823) match { case true => v823 }) }))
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
