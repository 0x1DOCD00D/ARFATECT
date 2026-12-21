package arfatect.gen.batch16

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1696:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (true match { case true => (0 match { case 0 => 3; case 1 => 2 }); case false => (false match { case true => 0; case false => (-1) }) })) })
  def f1(x: Int, y: Int): Int = ((x < (2 * (-1))) match { case true => (0 match { case 0 => y; case 1 => 0; case w18 => (0 match { case 0 => 3; case 1 => 0; case w589 => 0 }) }); case false => (7 match { case 0 => (true match { case true => 7; case false => (-2) }); case 1 => x; case w708 => ((-1) - (-1)) }) })
  def f2(x: Int, y: Int): Int = { val v352: Int = 7; 0 }
  def f3(x: Int, y: Int): Int = f2(((1 != 0) match { case true => f0(0, 0); case false => h1model(1) }), { val v310: Int = { val v33: Int = (-2); 0 }; 7 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (true match { case true => (0 match { case 0 => 3; case 1 => 2 }); case false => (false match { case true => 0; case false => (-1) }) })] }
  type F1[X <: Int, Y <: Int] <: Int = (X < (2 * (-1))) match { case true => (Tuple1[0] match { case Tuple1[0] => Y; case Tuple1[1] => 0; case Tuple1[w18] => (Tuple1[0] match { case Tuple1[0] => 3; case Tuple1[1] => 0; case Tuple1[w589] => 0 }) }); case false => (Tuple1[7] match { case Tuple1[0] => (true match { case true => 7; case false => (-2) }); case Tuple1[1] => X; case Tuple1[w708] => ((-1) - (-1)) }) }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[7] match { case Tuple1[v352] => ((v352 == v352) match { case true => 0 }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F2[((1 != 0) match { case true => F0[0, 0]; case false => H1[1] }), (Tuple1[(Tuple1[(-2)] match { case Tuple1[v33] => ((v33 == v33) match { case true => 0 }) })] match { case Tuple1[v310] => 7 })]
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
