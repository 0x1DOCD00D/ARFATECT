package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1518:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ({ val v929: Int = 2; 1 } / 7)) })
  def f1(x: Int, y: Int): Int = (h1model({ val v76: Int = 3; 1 }) * (-2))
  def f2(x: Int, y: Int): Int = (y * h2impl(h1model(0), f1(3, (-1))))
  def f3(x: Int, y: Int): Int = (({ val v356: Int = (-2); 7 } + ((-2) match { case 0 => (-2); case 1 => 7; case w926 => 3 })) match { case 0 => h2impl(x, { val v16: Int = 0; 1 }); case 1 => (-1); case w499 => ((false match { case true => (-1); case false => (-1) }) + (true match { case true => 0; case false => (-1) })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeDiv[(Tuple1[2] match { case Tuple1[v929] => ((v929 == v929) match { case true => 1 }) }), 7]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (H1[(Tuple1[3] match { case Tuple1[v76] => ((v76 == v76) match { case true => 1 }) })] * (-2))
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (Y * H2[H1[0], F1[H1, 3, (-1)]])
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((Tuple1[(-2)] match { case Tuple1[v356] => ((v356 == v356) match { case true => 7 }) }) + (Tuple1[(-2)] match { case Tuple1[0] => (-2); case Tuple1[1] => 7; case Tuple1[w926] => 3 }))] match { case Tuple1[0] => H2[X, (Tuple1[0] match { case Tuple1[v16] => ((v16 == v16) match { case true => 1 }) })]; case Tuple1[1] => (-1); case Tuple1[w499] => ((false match { case true => (-1); case false => (-1) }) + (true match { case true => 0; case false => (-1) })) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-1)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-1)]
