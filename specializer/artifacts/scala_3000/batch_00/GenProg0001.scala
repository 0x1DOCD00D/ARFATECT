package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0001:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = (({ val v520: Int = (-2); 1 } < ((-1) match { case 0 => 0; case 1 => (-1); case w958 => 2 })) match { case true => (3 - (1 match { case 0 => 0; case 1 => 3; case w257 => 2 })); case false => { val v756: Int = h1model(2); (-1) } })
  def f2(x: Int, y: Int): Int = 7
  def f3(x: Int, y: Int): Int = (f2((true match { case true => 0; case false => (-1) }), f2(7, 1)) match { case 0 => h2impl(x, (-1)); case 1 => 0; case w744 => { val v717: Int = (-1); (true match { case true => 3; case false => (-1) }) } })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((Tuple1[(-2)] match { case Tuple1[v520] => ((v520 == v520) match { case true => 1 }) }) < (Tuple1[(-1)] match { case Tuple1[0] => 0; case Tuple1[1] => (-1); case Tuple1[w958] => 2 })) match { case true => (3 - (Tuple1[1] match { case Tuple1[0] => 0; case Tuple1[1] => 3; case Tuple1[w257] => 2 })); case false => (Tuple1[H1[2]] match { case Tuple1[v756] => ((v756 == v756) match { case true => (-1) }) }) }
  type F2[X <: Int, Y <: Int] = 7
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F2[(true match { case true => 0; case false => (-1) }), F2[7, 1]]] match { case Tuple1[0] => H2[X, (-1)]; case Tuple1[1] => 0; case Tuple1[w744] => (Tuple1[(-1)] match { case Tuple1[v717] => ((v717 == v717) match { case true => (true match { case true => 3; case false => (-1) }) }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 3
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 3]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 3]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[4] =:= 3]
