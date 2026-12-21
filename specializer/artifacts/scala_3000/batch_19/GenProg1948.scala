package arfatect.gen.batch19

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1948:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (n - { val v606: Int = 0; (-2) })) })
  def f1(x: Int, y: Int): Int = { val v957: Int = ({ val v964: Int = (-1); 0 } match { case 0 => y; case 1 => ((-1) * 3); case w398 => ((-2) match { case 0 => 1; case 1 => (-2) }) }); 0 }
  def f2(x: Int, y: Int): Int = ((y != (false match { case true => 3; case false => (-2) })) match { case true => h2impl(f0((-1), 7), 3); case false => 0 })
  def f3(x: Int, y: Int): Int = { val v121: Int = (x - h1model(3)); ({ val v555: Int = (-1); 3 } / x) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (N - (Tuple1[0] match { case Tuple1[v606] => ((v606 == v606) match { case true => (-2) }) }))] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(Tuple1[(-1)] match { case Tuple1[v964] => ((v964 == v964) match { case true => 0 }) })] match { case Tuple1[0] => Y; case Tuple1[1] => ((-1) * 3); case Tuple1[w398] => ((-2) match { case 0 => 1; case 1 => (-2) }) })] match { case Tuple1[v957] => 0 }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (Y != (false match { case true => 3; case false => (-2) })) match { case true => H2[F0[(-1), 7], 3]; case false => 0 }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(X - H1[3])] match { case Tuple1[v121] => ((v121 == v121) match { case true => SafeDiv[(Tuple1[(-1)] match { case Tuple1[v555] => ((v555 == v555) match { case true => 3 }) }), X] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(2 - H1[3])] match { case Tuple1[v121_1] => ((v121_1 == v121_1) match { case true => 1 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-3)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 1]
