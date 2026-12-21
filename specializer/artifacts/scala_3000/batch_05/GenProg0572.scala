package arfatect.gen.batch05

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0572:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a match { case 0 => h1model(3); case 1 => n; case w949 => h2impl((-1), 1) })) })
  def f1(x: Int, y: Int): Int = (true match { case true => (0 + { val v586: Int = 3; 0 }); case false => { val v701: Int = y; { val v680: Int = 0; 0 } } })
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = h1model(1)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, H2, (N - 1), (Tuple1[A] match { case Tuple1[0] => H1[3]; case Tuple1[1] => N; case Tuple1[w949] => H2[(-1), 1] })] }
  type F1[X <: Int, Y <: Int] <: Int = true match { case true => (0 + (Tuple1[3] match { case Tuple1[v586] => ((v586 == v586) match { case true => 0 }) })); case false => (Tuple1[Y] match { case Tuple1[v701] => (Tuple1[0] match { case Tuple1[v680] => ((v680 == v680) match { case true => 0 }) }) }) }
  type F2[X <: Int, Y <: Int] = Y
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[1]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[1]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-2)]
