package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0813:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((1 match { case 0 => 2; case 1 => 0; case w500 => 7 }) match { case 0 => a; case 1 => { val v113: Int = 2; 7 }; case w608 => h2impl(2, 1) })) })
  def f1(x: Int, y: Int): Int = (((1 == 0) match { case true => y; case false => x }) match { case 0 => f0((false match { case true => (-2); case false => 0 }), h2impl((-2), 3)); case 1 => { val v793: Int = 2; 7 }; case w467 => 0 })
  def f2(x: Int, y: Int): Int = ((-2) match { case 0 => x; case 1 => x })
  def f3(x: Int, y: Int): Int = { val v489: Int = y; { val v267: Int = { val v860: Int = 2; 1 }; (1 * 0) } }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), (Tuple1[(Tuple1[1] match { case Tuple1[0] => 2; case Tuple1[1] => 0; case Tuple1[w500] => 7 })] match { case Tuple1[0] => A; case Tuple1[1] => (Tuple1[2] match { case Tuple1[v113] => ((v113 == v113) match { case true => 7 }) }); case Tuple1[w608] => H2[2, 1] })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((1 == 0) match { case true => Y; case false => X })] match { case Tuple1[0] => F0[H2, (false match { case true => (-2); case false => 0 }), H2[(-2), 3]]; case Tuple1[1] => (Tuple1[2] match { case Tuple1[v793] => ((v793 == v793) match { case true => 7 }) }); case Tuple1[w467] => 0 }
  type F2[X <: Int, Y <: Int] <: Int = (-2) match { case 0 => X; case 1 => X }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[v489] => (Tuple1[(Tuple1[2] match { case Tuple1[v860] => ((v860 == v860) match { case true => 1 }) })] match { case Tuple1[v267] => (1 * 0) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
