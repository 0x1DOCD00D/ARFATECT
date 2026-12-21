package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2689:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = ((!(0 == 0)) match { case true => f0(y, 2); case false => { val v171: Int = 1; ((-2) % (-1)) } })
  def f2(x: Int, y: Int): Int = ((y match { case 0 => (0 - 0); case 1 => (true match { case true => 0; case false => 3 }); case w805 => f0(0, 7) }) match { case 0 => y; case 1 => (-2); case w21 => { val v744: Int = w21; (7 match { case 0 => 0; case 1 => 7; case w804 => 1 }) } })
  def f3(x: Int, y: Int): Int = (({ val v538: Int = 3; 1 } <= x) match { case true => x; case false => (x match { case 0 => f1(3, (-2)); case 1 => { val v322: Int = 3; 0 }; case w348 => 3 }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] <: Int = ![(0 == 0)] match { case true => F0[Y, 2]; case false => (Tuple1[1] match { case Tuple1[v171] => ((v171 == v171) match { case true => SafeMod[(-2), (-1)] }) }) }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[Y] match { case Tuple1[0] => (0 - 0); case Tuple1[1] => (true match { case true => 0; case false => 3 }); case Tuple1[w805] => F0[0, 7] })] match { case Tuple1[0] => Y; case Tuple1[1] => (-2); case Tuple1[w21] => (Tuple1[w21] match { case Tuple1[v744] => (Tuple1[7] match { case Tuple1[0] => 0; case Tuple1[1] => 7; case Tuple1[w804] => 1 }) }) }
  type F3[X <: Int, Y <: Int] <: Int = ((Tuple1[3] match { case Tuple1[v538] => ((v538 == v538) match { case true => 1 }) }) <= X) match { case true => X; case false => (Tuple1[X] match { case Tuple1[0] => F1[3, (-2)]; case Tuple1[1] => (Tuple1[3] match { case Tuple1[v322] => ((v322 == v322) match { case true => 0 }) }); case Tuple1[w348] => 3 }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 3]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
