package arfatect.gen.batch23

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2369:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 == 7) match { case true => h1model((-2)); case false => n })) })
  def f1(x: Int, y: Int): Int = ((h2impl(1, 7) + h1model(3)) * (((-1) == (-2)) match { case true => { val v961: Int = 1; 1 }; case false => (-2) }))
  def f2(x: Int, y: Int): Int = f1((h1model(0) match { case 0 => ((-2) % (-2)); case 1 => y; case w527 => (7 match { case 0 => (-2); case 1 => 7 }) }), x)
  def f3(x: Int, y: Int): Int = h1model((f2((-1), 1) match { case 0 => ((-1) match { case 0 => 0; case 1 => 0 }); case 1 => (0 - (-1)); case w604 => w604 }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), ((0 == 7) match { case true => H1[(-2)]; case false => N })] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((H2[1, 7] + H1[3]) * (((-1) == (-2)) match { case true => (Tuple1[1] match { case Tuple1[v961] => ((v961 == v961) match { case true => 1 }) }); case false => (-2) }))
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[H1, H2, (Tuple1[H1[0]] match { case Tuple1[0] => SafeMod[(-2), (-2)]; case Tuple1[1] => Y; case Tuple1[w527] => (7 match { case 0 => (-2); case 1 => 7 }) }), X]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H1[(Tuple1[F2[H1, H2, (-1), 1]] match { case Tuple1[0] => ((-1) match { case 0 => 0; case 1 => 0 }); case Tuple1[1] => (0 - (-1)); case Tuple1[w604] => w604 })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H1[(Tuple1[(Tuple1[(Tuple1[H1[0]] match { case Tuple1[0] => 0; case Tuple1[1] => 1; case Tuple1[w527_1] => Stuck[7] })] match { case Tuple1[x_2] => ((H2[1, 7] + H1[3]) * (-2)) })] match { case Tuple1[0] => Stuck[(-1)]; case Tuple1[1] => 1; case Tuple1[w604_3] => w604_3 })]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
