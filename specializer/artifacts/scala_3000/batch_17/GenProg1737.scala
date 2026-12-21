package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1737:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((-2) * (true match { case true => 0; case false => 2 }))) })
  def f1(x: Int, y: Int): Int = { val v16: Int = (((-1) < 0) match { case true => y; case false => (1 match { case 0 => 3; case 1 => 7; case w373 => (-1) }) }); 7 }
  def f2(x: Int, y: Int): Int = ((false || (2 <= 0)) match { case true => ((-1) match { case 0 => y; case 1 => { val v383: Int = 2; (-1) }; case w688 => 0 }); case false => h1model((2 % 2)) })
  def f3(x: Int, y: Int): Int = (({ val v619: Int = 3; 0 } match { case 0 => { val v316: Int = 1; 1 }; case 1 => 7; case w296 => w296 }) match { case 0 => ((false || false) match { case true => (0 % 1); case false => x }); case 1 => f1({ val v38: Int = 1; 7 }, y); case w981 => 2 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((-2) * (true match { case true => 0; case false => 2 }))] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[(((-1) < 0) match { case true => Y; case false => (Tuple1[1] match { case Tuple1[0] => 3; case Tuple1[1] => 7; case Tuple1[w373] => (-1) }) })] match { case Tuple1[v16] => 7 }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (false || (2 <= 0)) match { case true => (Tuple1[(-1)] match { case Tuple1[0] => Y; case Tuple1[1] => (Tuple1[2] match { case Tuple1[v383] => ((v383 == v383) match { case true => (-1) }) }); case Tuple1[w688] => 0 }); case false => H1[SafeMod[2, 2]] }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(Tuple1[3] match { case Tuple1[v619] => ((v619 == v619) match { case true => 0 }) })] match { case Tuple1[0] => (Tuple1[1] match { case Tuple1[v316] => ((v316 == v316) match { case true => 1 }) }); case Tuple1[1] => 7; case Tuple1[w296] => w296 })] match { case Tuple1[0] => ((false || false) match { case true => SafeMod[0, 1]; case false => X }); case Tuple1[1] => F1[(Tuple1[1] match { case Tuple1[v38] => ((v38 == v38) match { case true => 7 }) }), Y]; case Tuple1[w981] => 2 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 7
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 7]
  val closedCheck1 = summon[F3[0, 1] =:= 7]
  val closedCheck2 = summon[F3[2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[4] =:= 7]
