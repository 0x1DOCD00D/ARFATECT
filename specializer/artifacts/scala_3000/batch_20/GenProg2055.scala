package arfatect.gen.batch20

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2055:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (0 / (true match { case true => (-1); case false => 2 }))) })
  def f1(x: Int, y: Int): Int = { val v857: Int = 7; x }
  def f2(x: Int, y: Int): Int = (({ val v587: Int = 1; 2 } match { case 0 => x; case 1 => (true match { case true => (-2); case false => (-1) }) }) match { case 0 => { val v835: Int = (2 / 7); (-2) }; case 1 => ({ val v755: Int = 3; 1 } match { case 0 => (0 % 7); case 1 => 1 }) })
  def f3(x: Int, y: Int): Int = (y match { case 0 => y; case 1 => ((2 < 2) match { case true => { val v314: Int = 0; 0 }; case false => 7 }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeDiv[0, (true match { case true => (-1); case false => 2 })]] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[7] match { case Tuple1[v857] => ((v857 == v857) match { case true => X }) }
  type F2[X <: Int, Y <: Int] <: Int = ((Tuple1[1] match { case Tuple1[v587] => ((v587 == v587) match { case true => 2 }) }) match { case 0 => X; case 1 => (true match { case true => (-2); case false => (-1) }) }) match { case 0 => (Tuple1[SafeDiv[2, 7]] match { case Tuple1[v835] => ((v835 == v835) match { case true => (-2) }) }); case 1 => ((Tuple1[3] match { case Tuple1[v755] => ((v755 == v755) match { case true => 1 }) }) match { case 0 => SafeMod[0, 7]; case 1 => 1 }) }
  type F3[X <: Int, Y <: Int] <: Int = Y match { case 0 => Y; case 1 => ((2 < 2) match { case true => (Tuple1[0] match { case Tuple1[v314] => ((v314 == v314) match { case true => 0 }) }); case false => 7 }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Y match { case 0 => Y; case 1 => 7 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 7]
  val closedCheck1 = summon[F3[0, 1] =:= 7]
  val closedCheck2 = summon[F3[2, 1] =:= 7]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 7]
