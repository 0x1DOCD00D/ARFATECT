package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0201:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ({ val v671: Int = 0; (-1) } match { case 0 => h1model(2); case 1 => (7 match { case 0 => 0; case 1 => 2; case w784 => 0 }); case w313 => (-1) })) })
  def f1(x: Int, y: Int): Int = f0(({ val v719: Int = 0; 0 } % x), y)
  def f2(x: Int, y: Int): Int = (x match { case 0 => y; case 1 => h2impl(f0(0, 0), (true match { case true => (-1); case false => 7 })); case w747 => (((-2) != 2) match { case true => y; case false => (1 match { case 0 => 0; case 1 => 3; case w969 => (-2) }) }) })
  def f3(x: Int, y: Int): Int = ({ val v724: Int = { val v277: Int = (-2); 1 }; (true match { case true => 1; case false => (-2) }) } match { case 0 => ((0 == 2) match { case true => (true match { case true => (-1); case false => (-1) }); case false => (2 match { case 0 => 0; case 1 => 7; case w622 => 1 }) }); case 1 => h1model((true match { case true => 2; case false => 3 })); case w404 => x })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[(Tuple1[0] match { case Tuple1[v671] => ((v671 == v671) match { case true => (-1) }) })] match { case Tuple1[0] => H1[2]; case Tuple1[1] => (Tuple1[7] match { case Tuple1[0] => 0; case Tuple1[1] => 2; case Tuple1[w784] => 0 }); case Tuple1[w313] => (-1) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, SafeMod[(Tuple1[0] match { case Tuple1[v719] => ((v719 == v719) match { case true => 0 }) }), X], Y]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[0] => Y; case Tuple1[1] => H2[F0[H1, 0, 0], (true match { case true => (-1); case false => 7 })]; case Tuple1[w747] => (((-2) != 2) match { case true => Y; case false => (Tuple1[1] match { case Tuple1[0] => 0; case Tuple1[1] => 3; case Tuple1[w969] => (-2) }) }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(Tuple1[(-2)] match { case Tuple1[v277] => ((v277 == v277) match { case true => 1 }) })] match { case Tuple1[v724] => (true match { case true => 1; case false => (-2) }) })] match { case Tuple1[0] => ((0 == 2) match { case true => (true match { case true => (-1); case false => (-1) }); case false => (Tuple1[2] match { case Tuple1[0] => 0; case Tuple1[1] => 7; case Tuple1[w622] => 1 }) }); case Tuple1[1] => H1[(true match { case true => 2; case false => 3 })]; case Tuple1[w404] => X }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 1]
