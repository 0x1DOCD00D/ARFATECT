package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1581:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((-1) match { case 0 => (1 / 1); case 1 => 1; case w514 => (true match { case true => 0; case false => 0 }) })) })
  def f1(x: Int, y: Int): Int = (x * { val v593: Int = (0 match { case 0 => 2; case 1 => 0; case w374 => 0 }); (false match { case true => 0; case false => (-1) }) })
  def f2(x: Int, y: Int): Int = h2impl({ val v89: Int = ((-2) + 1); 2 }, ((0 < 1) match { case true => h2impl(1, 3); case false => y }))
  def f3(x: Int, y: Int): Int = ((x match { case 0 => (1 / (-1)); case 1 => 2 }) match { case 0 => (3 / (0 match { case 0 => 2; case 1 => (-1); case w445 => (-2) })); case 1 => 0 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(-1)] match { case Tuple1[0] => SafeDiv[1, 1]; case Tuple1[1] => 1; case Tuple1[w514] => (true match { case true => 0; case false => 0 }) })] }
  type F1[X <: Int, Y <: Int] = (X * (Tuple1[(Tuple1[0] match { case Tuple1[0] => 2; case Tuple1[1] => 0; case Tuple1[w374] => 0 })] match { case Tuple1[v593] => (false match { case true => 0; case false => (-1) }) }))
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(Tuple1[((-2) + 1)] match { case Tuple1[v89] => ((v89 == v89) match { case true => 2 }) }), ((0 < 1) match { case true => H2[1, 3]; case false => Y })]
  type F3[X <: Int, Y <: Int] <: Int = (X match { case 0 => SafeDiv[1, (-1)]; case 1 => 2 }) match { case 0 => SafeDiv[3, (Tuple1[0] match { case Tuple1[0] => 2; case Tuple1[1] => (-1); case Tuple1[w445] => (-2) })]; case 1 => 0 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Stuck[2] match { case 0 => 1; case 1 => 0 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
