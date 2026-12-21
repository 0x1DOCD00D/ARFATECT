package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1528:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (-2)) })
  def f1(x: Int, y: Int): Int = h1model(f0((1 / (-1)), h1model((-1))))
  def f2(x: Int, y: Int): Int = (x match { case 0 => h1model(y); case 1 => 3; case w49 => ((-2) - ((-2) match { case 0 => (-2); case 1 => 0; case w464 => 1 })) })
  def f3(x: Int, y: Int): Int = (((true match { case true => 0; case false => (-1) }) <= (0 / (-2))) match { case true => ((3 match { case 0 => 7; case 1 => 7; case w960 => 0 }) match { case 0 => { val v73: Int = 0; 0 }; case 1 => h1model(2); case w131 => 0 }); case false => ((true && false) match { case true => { val v512: Int = 3; 7 }; case false => h2impl(2, (-1)) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (-2)] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[F0[SafeDiv[1, (-1)], H1[(-1)]]]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[0] => H1[Y]; case Tuple1[1] => 3; case Tuple1[w49] => ((-2) - (Tuple1[(-2)] match { case Tuple1[0] => (-2); case Tuple1[1] => 0; case Tuple1[w464] => 1 })) }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((true match { case true => 0; case false => (-1) }) <= SafeDiv[0, (-2)]) match { case true => (Tuple1[(Tuple1[3] match { case Tuple1[0] => 7; case Tuple1[1] => 7; case Tuple1[w960] => 0 })] match { case Tuple1[0] => (Tuple1[0] match { case Tuple1[v73] => ((v73 == v73) match { case true => 0 }) }); case Tuple1[1] => H1[2]; case Tuple1[w131] => 0 }); case false => ((true && false) match { case true => (Tuple1[3] match { case Tuple1[v512] => ((v512 == v512) match { case true => 7 }) }); case false => H2[2, (-1)] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
