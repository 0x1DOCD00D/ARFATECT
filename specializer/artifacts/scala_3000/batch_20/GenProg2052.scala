package arfatect.gen.batch20

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2052:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 0) })
  def f1(x: Int, y: Int): Int = ((!(7 < 2)) match { case true => h1model(h1model(7)); case false => f0((2 % (-2)), { val v44: Int = (-1); (-2) }) })
  def f2(x: Int, y: Int): Int = (f1((true match { case true => 0; case false => 0 }), (7 match { case 0 => (-1); case 1 => (-2); case w600 => 2 })) % f0(h1model((-1)), (0 + (-1))))
  def f3(x: Int, y: Int): Int = ((f1(1, 0) match { case 0 => x; case 1 => (-1); case w52 => f0(3, 1) }) * (-1))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 0] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![(7 < 2)] match { case true => H1[H1[7]]; case false => F0[SafeMod[2, (-2)], (Tuple1[(-1)] match { case Tuple1[v44] => ((v44 == v44) match { case true => (-2) }) })] }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[F1[H1, (true match { case true => 0; case false => 0 }), (Tuple1[7] match { case Tuple1[0] => (-1); case Tuple1[1] => (-2); case Tuple1[w600] => 2 })], F0[H1[(-1)], (0 + (-1))]]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[F1[H1, 1, 0]] match { case Tuple1[0] => X; case Tuple1[1] => (-1); case Tuple1[w52] => F0[3, 1] }) * (-1))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = ((Tuple1[H1[H1[7]]] match { case Tuple1[0] => 2; case Tuple1[1] => (-1); case Tuple1[w52_1] => 0 }) * (-1))
  
  // Compile-time obligations (closed TLP + specialized RTLO)
