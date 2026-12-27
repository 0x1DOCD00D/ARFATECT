package arfatect.gen.batch05

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0548:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v851: Int = (false match { case true => 1; case false => 1 }); n }) })
  def f1(x: Int, y: Int): Int = (y / (x match { case 0 => h1model(0); case 1 => (0 * 1); case w487 => { val v977: Int = 1; (-1) } }))
  def f2(x: Int, y: Int): Int = (false match { case true => ((0 < (-1)) match { case true => f1(0, 7); case false => x }); case false => f0({ val v4: Int = (-2); 7 }, (1 - 0)) })
  def f3(x: Int, y: Int): Int = ((!true) match { case true => 1; case false => (f2(7, 3) match { case 0 => (0 / (-1)); case 1 => (2 + 0); case w215 => x }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(false match { case true => 1; case false => 1 })] match { case Tuple1[v851] => N })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[Y, (Tuple1[X] match { case Tuple1[0] => H1[0]; case Tuple1[1] => (0 * 1); case Tuple1[w487] => (Tuple1[1] match { case Tuple1[v977] => ((v977 == v977) match { case true => (-1) }) }) })]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = false match { case true => ((0 < (-1)) match { case true => F1[H1, 0, 7]; case false => X }); case false => F0[(Tuple1[(-2)] match { case Tuple1[v4] => ((v4 == v4) match { case true => 7 }) }), (1 - 0)] }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![true] match { case true => 1; case false => (Tuple1[F2[H1, 7, 3]] match { case Tuple1[0] => SafeDiv[0, (-1)]; case Tuple1[1] => (2 + 0); case Tuple1[w215] => X }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 2]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 2]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
