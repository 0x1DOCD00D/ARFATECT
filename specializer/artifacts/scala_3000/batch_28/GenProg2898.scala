package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2898:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v798: Int = (false match { case true => 1; case false => 0 }); (false match { case true => (-2); case false => 0 }) }) })
  def f1(x: Int, y: Int): Int = h1model((-1))
  def f2(x: Int, y: Int): Int = ({ val v536: Int = (false match { case true => 3; case false => 2 }); (2 - 0) } match { case 0 => ((2 != (-2)) match { case true => { val v377: Int = 3; 0 }; case false => 7 }); case 1 => (y match { case 0 => 3; case 1 => { val v267: Int = 0; 7 }; case w34 => 0 }); case w323 => ((!false) match { case true => y; case false => y }) })
  def f3(x: Int, y: Int): Int = (((1 * 0) * (3 match { case 0 => 2; case 1 => 1 })) % x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(false match { case true => 1; case false => 0 })] match { case Tuple1[v798] => (false match { case true => (-2); case false => 0 }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(-1)]
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(false match { case true => 3; case false => 2 })] match { case Tuple1[v536] => (2 - 0) })] match { case Tuple1[0] => ((2 != (-2)) match { case true => (Tuple1[3] match { case Tuple1[v377] => ((v377 == v377) match { case true => 0 }) }); case false => 7 }); case Tuple1[1] => (Tuple1[Y] match { case Tuple1[0] => 3; case Tuple1[1] => (Tuple1[0] match { case Tuple1[v267] => ((v267 == v267) match { case true => 7 }) }); case Tuple1[w34] => 0 }); case Tuple1[w323] => (![false] match { case true => Y; case false => Y }) }
  type F3[X <: Int, Y <: Int] = SafeMod[((1 * 0) * (3 match { case 0 => 2; case 1 => 1 })), X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeMod[(0 * Stuck[3]), 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
