package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0853:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a % a)) })
  def f1(x: Int, y: Int): Int = (((true match { case true => 0; case false => 1 }) == (false match { case true => (-2); case false => 0 })) match { case true => 2; case false => { val v399: Int = h1model(0); h1model((-1)) } })
  def f2(x: Int, y: Int): Int = ({ val v256: Int = (1 match { case 0 => 2; case 1 => 1 }); y } % x)
  def f3(x: Int, y: Int): Int = ({ val v22: Int = { val v12: Int = 2; (-1) }; x } - { val v647: Int = 1; f1(7, 1) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeMod[A, A]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((true match { case true => 0; case false => 1 }) == (false match { case true => (-2); case false => 0 })) match { case true => 2; case false => (Tuple1[H1[0]] match { case Tuple1[v399] => ((v399 == v399) match { case true => H1[(-1)] }) }) }
  type F2[X <: Int, Y <: Int] = SafeMod[(Tuple1[(1 match { case 0 => 2; case 1 => 1 })] match { case Tuple1[v256] => Y }), X]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[(Tuple1[2] match { case Tuple1[v12] => ((v12 == v12) match { case true => (-1) }) })] match { case Tuple1[v22] => X }) - (Tuple1[1] match { case Tuple1[v647] => ((v647 == v647) match { case true => F1[H1, 7, 1] }) }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
