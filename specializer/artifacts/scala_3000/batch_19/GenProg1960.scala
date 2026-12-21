package arfatect.gen.batch19

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1960:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h2impl(7, 3) % n)) })
  def f1(x: Int, y: Int): Int = (((0 % (-1)) - 3) match { case 0 => h1model(x); case 1 => { val v659: Int = x; 0 } })
  def f2(x: Int, y: Int): Int = f0({ val v422: Int = ((-2) match { case 0 => 1; case 1 => 1; case w710 => 0 }); (7 match { case 0 => 1; case 1 => 1; case w829 => 2 }) }, (-2))
  def f3(x: Int, y: Int): Int = (true match { case true => (h1model(2) match { case 0 => { val v860: Int = (-1); 0 }; case 1 => 1; case w174 => ((-2) % (-1)) }); case false => (x / (false match { case true => 3; case false => 7 })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), SafeMod[H2[7, 3], N]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (SafeMod[0, (-1)] - 3) match { case 0 => H1[X]; case 1 => (Tuple1[X] match { case Tuple1[v659] => 0 }) }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H2, (Tuple1[(Tuple1[(-2)] match { case Tuple1[0] => 1; case Tuple1[1] => 1; case Tuple1[w710] => 0 })] match { case Tuple1[v422] => (Tuple1[7] match { case Tuple1[0] => 1; case Tuple1[1] => 1; case Tuple1[w829] => 2 }) }), (-2)]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = true match { case true => (Tuple1[H1[2]] match { case Tuple1[0] => (Tuple1[(-1)] match { case Tuple1[v860] => ((v860 == v860) match { case true => 0 }) }); case Tuple1[1] => 1; case Tuple1[w174] => SafeMod[(-2), (-1)] }); case false => SafeDiv[X, (false match { case true => 3; case false => 7 })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[2]] match { case Tuple1[0] => 0; case Tuple1[1] => 1; case Tuple1[w174_1] => 0 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 1]
