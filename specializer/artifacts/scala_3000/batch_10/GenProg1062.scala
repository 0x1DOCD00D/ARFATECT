package arfatect.gen.batch10

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1062:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((true match { case true => 3; case false => 1 }) match { case 0 => h1model(0); case 1 => a; case w42 => h2impl((-1), (-1)) })) })
  def f1(x: Int, y: Int): Int = f0(((false match { case true => 1; case false => (-2) }) % x), ({ val v302: Int = (-1); 2 } match { case 0 => { val v996: Int = 0; 0 }; case 1 => f0(7, (-1)) }))
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = 3

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, H2, (N - 1), (Tuple1[(true match { case true => 3; case false => 1 })] match { case Tuple1[0] => H1[0]; case Tuple1[1] => A; case Tuple1[w42] => H2[(-1), (-1)] })] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, H2, SafeMod[(false match { case true => 1; case false => (-2) }), X], ((Tuple1[(-1)] match { case Tuple1[v302] => ((v302 == v302) match { case true => 2 }) }) match { case 0 => (Tuple1[0] match { case Tuple1[v996] => ((v996 == v996) match { case true => 0 }) }); case 1 => F0[H1, H2, 7, (-1)] })]
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] = 3
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 3
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 3]
  val closedCheck1 = summon[F3[0, 1] =:= 3]
  val closedCheck2 = summon[F3[2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[4] =:= 3]
