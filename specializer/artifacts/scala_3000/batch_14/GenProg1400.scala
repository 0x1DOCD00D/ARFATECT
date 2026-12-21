package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1400:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model({ val v762: Int = 0; 2 })) })
  def f1(x: Int, y: Int): Int = ((x match { case 0 => h1model(3); case 1 => f0(3, 1) }) % h2impl(7, ((-1) % 2)))
  def f2(x: Int, y: Int): Int = ((1 <= h2impl((-1), 7)) match { case true => h2impl(h1model(0), y); case false => ((2 < 7) match { case true => h2impl(1, 2); case false => (false match { case true => (-1); case false => 0 }) }) })
  def f3(x: Int, y: Int): Int = ((((-1) % (-1)) % ((-1) match { case 0 => 2; case 1 => 1; case w910 => 0 })) * { val v145: Int = 0; (false match { case true => 3; case false => 0 }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(Tuple1[0] match { case Tuple1[v762] => ((v762 == v762) match { case true => 2 }) })]] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[(X match { case 0 => H1[3]; case 1 => F0[H1, 3, 1] }), H2[7, SafeMod[(-1), 2]]]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (1 <= H2[(-1), 7]) match { case true => H2[H1[0], Y]; case false => ((2 < 7) match { case true => H2[1, 2]; case false => (false match { case true => (-1); case false => 0 }) }) }
  type F3[X <: Int, Y <: Int] = (SafeMod[SafeMod[(-1), (-1)], (Tuple1[(-1)] match { case Tuple1[0] => 2; case Tuple1[1] => 1; case Tuple1[w910] => 0 })] * (Tuple1[0] match { case Tuple1[v145] => ((v145 == v145) match { case true => (false match { case true => 3; case false => 0 }) }) }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (SafeMod[0, 0] * 0)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
