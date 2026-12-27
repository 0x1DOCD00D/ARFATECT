package arfatect.gen.batch06

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0689:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model(0) match { case 0 => { val v444: Int = 3; 1 }; case 1 => h1model(0); case w804 => (false match { case true => 2; case false => 2 }) })) })
  def f1(x: Int, y: Int): Int = ((((-2) <= 2) && (2 <= (-2))) match { case true => ((true || true) match { case true => ((-2) / 0); case false => (-2) }); case false => 7 })
  def f2(x: Int, y: Int): Int = (((2 != (-2)) || (1 == (-2))) match { case true => x; case false => x })
  def f3(x: Int, y: Int): Int = { val v731: Int = ({ val v568: Int = 3; 2 } * ((-2) match { case 0 => 7; case 1 => (-2) })); (h2impl(0, 0) match { case 0 => y; case 1 => { val v126: Int = 3; (-2) }; case w267 => x }) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[H1[0]] match { case Tuple1[0] => (Tuple1[3] match { case Tuple1[v444] => ((v444 == v444) match { case true => 1 }) }); case Tuple1[1] => H1[0]; case Tuple1[w804] => (false match { case true => 2; case false => 2 }) })] }
  type F1[X <: Int, Y <: Int] <: Int = (((-2) <= 2) && (2 <= (-2))) match { case true => ((true || true) match { case true => SafeDiv[(-2), 0]; case false => (-2) }); case false => 7 }
  type F2[X <: Int, Y <: Int] <: Int = ((2 != (-2)) || (1 == (-2))) match { case true => X; case false => X }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((Tuple1[3] match { case Tuple1[v568] => ((v568 == v568) match { case true => 2 }) }) * ((-2) match { case 0 => 7; case 1 => (-2) }))] match { case Tuple1[v731] => ((v731 == v731) match { case true => (Tuple1[H2[0, 0]] match { case Tuple1[0] => Y; case Tuple1[1] => (Tuple1[3] match { case Tuple1[v126] => ((v126 == v126) match { case true => (-2) }) }); case Tuple1[w267] => X }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(2 * Stuck[(-2)])] match { case Tuple1[v731_1] => ((v731_1 == v731_1) match { case true => (Tuple1[H2[0, 0]] match { case Tuple1[0] => Y; case Tuple1[1] => (-2); case Tuple1[w267_2] => 2 }) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
