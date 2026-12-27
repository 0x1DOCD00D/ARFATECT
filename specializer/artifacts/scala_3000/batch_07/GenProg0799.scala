package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0799:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 1) })
  def f1(x: Int, y: Int): Int = f0(h2impl((true match { case true => (-1); case false => 2 }), f0((-1), 7)), { val v705: Int = { val v888: Int = (-1); 7 }; y })
  def f2(x: Int, y: Int): Int = (((false || false) match { case true => (7 / 3); case false => y }) - (3 match { case 0 => f0((-1), 0); case 1 => h2impl(0, 2); case w851 => x }))
  def f3(x: Int, y: Int): Int = { val v843: Int = y; h2impl(7, (0 match { case 0 => 2; case 1 => 7; case w530 => 0 })) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 1] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H2[(true match { case true => (-1); case false => 2 }), F0[(-1), 7]], (Tuple1[(Tuple1[(-1)] match { case Tuple1[v888] => ((v888 == v888) match { case true => 7 }) })] match { case Tuple1[v705] => Y })]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (((false || false) match { case true => SafeDiv[7, 3]; case false => Y }) - (Tuple1[3] match { case Tuple1[0] => F0[(-1), 0]; case Tuple1[1] => H2[0, 2]; case Tuple1[w851] => X }))
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[v843] => H2[7, (Tuple1[0] match { case Tuple1[0] => 2; case Tuple1[1] => 7; case Tuple1[w530] => 0 })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[7, 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 19]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 19]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 19]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 19]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 19]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 19]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 19]
