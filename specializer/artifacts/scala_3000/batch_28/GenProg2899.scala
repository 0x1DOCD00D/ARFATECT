package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2899:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 / 2) + a)) })
  def f1(x: Int, y: Int): Int = { val v534: Int = ((2 == 1) match { case true => 3; case false => y }); (x match { case 0 => v534; case 1 => 0; case w761 => v534 }) }
  def f2(x: Int, y: Int): Int = { val v945: Int = ((0 - 0) / h2impl((-2), 0)); 3 }
  def f3(x: Int, y: Int): Int = ((((-1) != 3) match { case true => { val v861: Int = 2; 7 }; case false => (true match { case true => 2; case false => 0 }) }) % ((2 - 3) * f0((-1), 0)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (SafeDiv[0, 2] + A)] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[((2 == 1) match { case true => 3; case false => Y })] match { case Tuple1[v534] => (Tuple1[X] match { case Tuple1[0] => v534; case Tuple1[1] => 0; case Tuple1[w761] => v534 }) }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[(0 - 0), H2[(-2), 0]]] match { case Tuple1[v945] => ((v945 == v945) match { case true => 3 }) }
  type F3[X <: Int, Y <: Int] = SafeMod[(((-1) != 3) match { case true => (Tuple1[2] match { case Tuple1[v861] => ((v861 == v861) match { case true => 7 }) }); case false => (true match { case true => 2; case false => 0 }) }), ((2 - 3) * F0[(-1), 0])]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeMod[7, 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
