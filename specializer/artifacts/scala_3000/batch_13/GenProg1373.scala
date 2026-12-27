package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1373:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-2) + 1) match { case 0 => (-1); case 1 => n; case w839 => h1model(2) })) })
  def f1(x: Int, y: Int): Int = h2impl({ val v570: Int = { val v168: Int = (-2); 7 }; h2impl(0, 0) }, (((-2) != 0) match { case true => y; case false => { val v103: Int = (-1); (-1) } }))
  def f2(x: Int, y: Int): Int = ((!((-2) <= 1)) match { case true => h2impl(x, 2); case false => { val v655: Int = { val v920: Int = (-1); 1 }; h2impl(3, 2) } })
  def f3(x: Int, y: Int): Int = f0(7, (-2))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[((-2) + 1)] match { case Tuple1[0] => (-1); case Tuple1[1] => N; case Tuple1[w839] => H1[2] })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(Tuple1[(Tuple1[(-2)] match { case Tuple1[v168] => ((v168 == v168) match { case true => 7 }) })] match { case Tuple1[v570] => H2[0, 0] }), (((-2) != 0) match { case true => Y; case false => (Tuple1[(-1)] match { case Tuple1[v103] => ((v103 == v103) match { case true => (-1) }) }) })]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![((-2) <= 1)] match { case true => H2[X, 2]; case false => (Tuple1[(Tuple1[(-1)] match { case Tuple1[v920] => ((v920 == v920) match { case true => 1 }) })] match { case Tuple1[v655] => H2[3, 2] }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, 7, (-2)]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[2]] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => (Tuple1[H1[2]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => (Tuple1[H1[2]] match { case Tuple1[a_3] => ((a_3 == a_3) match { case true => (Tuple1[H1[2]] match { case Tuple1[a_4] => ((a_4 == a_4) match { case true => (Tuple1[H1[2]] match { case Tuple1[a_5] => ((a_5 == a_5) match { case true => (Tuple1[H1[2]] match { case Tuple1[a_6] => ((a_6 == a_6) match { case true => (Tuple1[H1[2]] match { case Tuple1[a_7] => ((a_7 == a_7) match { case true => a_7 }) }) }) }) }) }) }) }) }) }) }) }) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 1]
