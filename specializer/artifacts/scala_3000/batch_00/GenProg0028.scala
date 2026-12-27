package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0028:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((1 != 3) match { case true => (false match { case true => 0; case false => 0 }); case false => (true match { case true => (-1); case false => 0 }) })) })
  def f1(x: Int, y: Int): Int = ((y match { case 0 => (false match { case true => 0; case false => (-2) }); case 1 => (7 / 2) }) match { case 0 => f0(x, (true match { case true => 3; case false => 0 })); case 1 => ((2 / 7) match { case 0 => (false match { case true => 1; case false => (-1) }); case 1 => { val v385: Int = 1; 0 }; case w122 => y }); case w293 => h2impl(x, ((-2) match { case 0 => 0; case 1 => 1 })) })
  def f2(x: Int, y: Int): Int = { val v345: Int = ((0 match { case 0 => 0; case 1 => 7; case w767 => 1 }) - ((-1) - (-2))); (2 match { case 0 => x; case 1 => h2impl(0, 0); case w221 => (0 match { case 0 => 0; case 1 => 2; case w742 => 2 }) }) }
  def f3(x: Int, y: Int): Int = x

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((1 != 3) match { case true => (false match { case true => 0; case false => 0 }); case false => (true match { case true => (-1); case false => 0 }) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Y match { case 0 => (false match { case true => 0; case false => (-2) }); case 1 => SafeDiv[7, 2] })] match { case Tuple1[0] => F0[X, (true match { case true => 3; case false => 0 })]; case Tuple1[1] => (Tuple1[SafeDiv[2, 7]] match { case Tuple1[0] => (false match { case true => 1; case false => (-1) }); case Tuple1[1] => (Tuple1[1] match { case Tuple1[v385] => ((v385 == v385) match { case true => 0 }) }); case Tuple1[w122] => Y }); case Tuple1[w293] => H2[X, ((-2) match { case 0 => 0; case 1 => 1 })] }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => 7; case Tuple1[w767] => 1 }) - ((-1) - (-2)))] match { case Tuple1[v345] => ((v345 == v345) match { case true => (Tuple1[2] match { case Tuple1[0] => X; case Tuple1[1] => H2[0, 0]; case Tuple1[w221] => (Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => 2; case Tuple1[w742] => 2 }) }) }) }
  type F3[X <: Int, Y <: Int] = X
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
