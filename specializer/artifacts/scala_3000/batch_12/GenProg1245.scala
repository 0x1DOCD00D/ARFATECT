package arfatect.gen.batch12

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1245:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((7 < 3) match { case true => { val v878: Int = (-1); 7 }; case false => { val v748: Int = 0; 2 } })) })
  def f1(x: Int, y: Int): Int = ((0 == f0(7, (-2))) match { case true => y; case false => y })
  def f2(x: Int, y: Int): Int = f1((((-1) < 1) match { case true => (true match { case true => 1; case false => 0 }); case false => (0 + (-1)) }), (h2impl((-2), 0) match { case 0 => (7 match { case 0 => (-1); case 1 => 3 }); case 1 => 0 }))
  def f3(x: Int, y: Int): Int = { val v8: Int = y; (f2((-1), (-2)) / y) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((7 < 3) match { case true => (Tuple1[(-1)] match { case Tuple1[v878] => ((v878 == v878) match { case true => 7 }) }); case false => (Tuple1[0] match { case Tuple1[v748] => ((v748 == v748) match { case true => 2 }) }) })] }
  type F1[X <: Int, Y <: Int] <: Int = (0 == F0[7, (-2)]) match { case true => Y; case false => Y }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[(((-1) < 1) match { case true => (true match { case true => 1; case false => 0 }); case false => (0 + (-1)) }), (H2[(-2), 0] match { case 0 => (7 match { case 0 => (-1); case 1 => 3 }); case 1 => 0 })]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[v8] => SafeDiv[F2[H2, (-1), (-2)], Y] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = SafeDiv[(Tuple1[(H2[(-2), 0] match { case 0 => Stuck[7]; case 1 => 0 })] match { case Tuple1[y_1] => y_1 }), Y]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
