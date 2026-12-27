package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0871:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ({ val v407: Int = 1; (-2) } match { case 0 => n; case 1 => n; case w911 => h1model((-2)) })) })
  def f1(x: Int, y: Int): Int = f0(({ val v809: Int = (-1); 2 } match { case 0 => (0 - (-2)); case 1 => (1 % 0) }), ((1 + 3) + x))
  def f2(x: Int, y: Int): Int = (false match { case true => ((false || true) match { case true => 0; case false => (2 / 1) }); case false => 2 })
  def f3(x: Int, y: Int): Int = (((true match { case true => (-2); case false => 7 }) match { case 0 => (false match { case true => 2; case false => 3 }); case 1 => { val v94: Int = 0; (-1) }; case w563 => (-1) }) match { case 0 => f0(((-1) match { case 0 => (-2); case 1 => 0; case w670 => (-2) }), (0 - 0)); case 1 => (y match { case 0 => (3 - (-1)); case 1 => { val v774: Int = 3; (-1) }; case w855 => (0 + (-2)) }); case w314 => ((3 match { case 0 => 0; case 1 => (-1); case w578 => 0 }) * (7 * 7)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[(Tuple1[1] match { case Tuple1[v407] => ((v407 == v407) match { case true => (-2) }) })] match { case Tuple1[0] => N; case Tuple1[1] => N; case Tuple1[w911] => H1[(-2)] })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, ((Tuple1[(-1)] match { case Tuple1[v809] => ((v809 == v809) match { case true => 2 }) }) match { case 0 => (0 - (-2)); case 1 => SafeMod[1, 0] }), ((1 + 3) + X)]
  type F2[X <: Int, Y <: Int] <: Int = false match { case true => ((false || true) match { case true => 0; case false => SafeDiv[2, 1] }); case false => 2 }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(true match { case true => (-2); case false => 7 })] match { case Tuple1[0] => (false match { case true => 2; case false => 3 }); case Tuple1[1] => (Tuple1[0] match { case Tuple1[v94] => ((v94 == v94) match { case true => (-1) }) }); case Tuple1[w563] => (-1) })] match { case Tuple1[0] => F0[H1, (Tuple1[(-1)] match { case Tuple1[0] => (-2); case Tuple1[1] => 0; case Tuple1[w670] => (-2) }), (0 - 0)]; case Tuple1[1] => (Tuple1[Y] match { case Tuple1[0] => (3 - (-1)); case Tuple1[1] => (Tuple1[3] match { case Tuple1[v774] => ((v774 == v774) match { case true => (-1) }) }); case Tuple1[w855] => (0 + (-2)) }); case Tuple1[w314] => ((Tuple1[3] match { case Tuple1[0] => 0; case Tuple1[1] => (-1); case Tuple1[w578] => 0 }) * (7 * 7)) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
