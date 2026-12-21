package arfatect.gen.batch09

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0905:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = ({ val v312: Int = f0((-2), 1); (2 / 3) } + { val v141: Int = (2 - 3); (1 / 7) })
  def f2(x: Int, y: Int): Int = (h1model((-2)) match { case 0 => (true match { case true => x; case false => x }); case 1 => y; case w794 => h1model((true match { case true => 0; case false => 3 })) })
  def f3(x: Int, y: Int): Int = ({ val v471: Int = (7 % 3); f0((-1), 7) } - f0((3 + 2), { val v679: Int = (-1); 1 }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = ((Tuple1[F0[(-2), 1]] match { case Tuple1[v312] => ((v312 == v312) match { case true => SafeDiv[2, 3] }) }) + (Tuple1[(2 - 3)] match { case Tuple1[v141] => ((v141 == v141) match { case true => SafeDiv[1, 7] }) }))
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[(-2)]] match { case Tuple1[0] => (true match { case true => X; case false => X }); case Tuple1[1] => Y; case Tuple1[w794] => H1[(true match { case true => 0; case false => 3 })] }
  type F3[X <: Int, Y <: Int] = ((Tuple1[SafeMod[7, 3]] match { case Tuple1[v471] => ((v471 == v471) match { case true => F0[(-1), 7] }) }) - F0[(3 + 2), (Tuple1[(-1)] match { case Tuple1[v679] => ((v679 == v679) match { case true => 1 }) })])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 6
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 6]
  val closedCheck1 = summon[F3[0, 1] =:= 6]
  val closedCheck2 = summon[F3[2, 1] =:= 6]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 6]
  val rtloCheck1 = summon[Resf3_0[0] =:= 6]
  val rtloCheck2 = summon[Resf3_0[1] =:= 6]
  val rtloCheck3 = summon[Resf3_0[4] =:= 6]
