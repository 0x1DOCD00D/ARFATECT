package arfatect.gen.batch05

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0597:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 0) })
  def f1(x: Int, y: Int): Int = f0(7, (x + h2impl(7, 2)))
  def f2(x: Int, y: Int): Int = ((y < y) match { case true => { val v249: Int = { val v894: Int = (-1); 0 }; (1 match { case 0 => 3; case 1 => 2; case w662 => 1 }) }; case false => ({ val v666: Int = 0; 3 } + (-1)) })
  def f3(x: Int, y: Int): Int = (((7 < 2) match { case true => (0 % 0); case false => { val v297: Int = (-1); 0 } }) match { case 0 => ((false match { case true => (-2); case false => 1 }) % x); case 1 => ((1 < (-1)) match { case true => h1model(1); case false => { val v734: Int = 7; 2 } }); case w618 => { val v963: Int = h2impl((-2), 0); ((-2) + (-1)) } })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 0] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[7, (X + H2[7, 2])]
  type F2[X <: Int, Y <: Int] <: Int = (Y < Y) match { case true => (Tuple1[(Tuple1[(-1)] match { case Tuple1[v894] => ((v894 == v894) match { case true => 0 }) })] match { case Tuple1[v249] => (Tuple1[1] match { case Tuple1[0] => 3; case Tuple1[1] => 2; case Tuple1[w662] => 1 }) }); case false => ((Tuple1[0] match { case Tuple1[v666] => ((v666 == v666) match { case true => 3 }) }) + (-1)) }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((7 < 2) match { case true => SafeMod[0, 0]; case false => (Tuple1[(-1)] match { case Tuple1[v297] => ((v297 == v297) match { case true => 0 }) }) })] match { case Tuple1[0] => SafeMod[(false match { case true => (-2); case false => 1 }), X]; case Tuple1[1] => ((1 < (-1)) match { case true => H1[1]; case false => (Tuple1[7] match { case Tuple1[v734] => ((v734 == v734) match { case true => 2 }) }) }); case Tuple1[w618] => (Tuple1[H2[(-2), 0]] match { case Tuple1[v963] => ((v963 == v963) match { case true => ((-2) + (-1)) }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 1
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 1]
