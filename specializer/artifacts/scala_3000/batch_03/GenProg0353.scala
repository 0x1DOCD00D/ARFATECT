package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0353:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = ((!((-2) < (-2))) match { case true => x; case false => h2impl(y, (1 match { case 0 => 3; case 1 => 0; case w758 => 3 })) })
  def f2(x: Int, y: Int): Int = (-1)
  def f3(x: Int, y: Int): Int = (((1 match { case 0 => 3; case 1 => 7; case w597 => (-2) }) != { val v675: Int = (-2); 3 }) match { case true => h2impl({ val v217: Int = 3; (-1) }, (0 % 0)); case false => { val v536: Int = 3; h1model(1) } })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![((-2) < (-2))] match { case true => X; case false => H2[Y, (Tuple1[1] match { case Tuple1[0] => 3; case Tuple1[1] => 0; case Tuple1[w758] => 3 })] }
  type F2[X <: Int, Y <: Int] = (-1)
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((Tuple1[1] match { case Tuple1[0] => 3; case Tuple1[1] => 7; case Tuple1[w597] => (-2) }) != (Tuple1[(-2)] match { case Tuple1[v675] => ((v675 == v675) match { case true => 3 }) })) match { case true => H2[(Tuple1[3] match { case Tuple1[v217] => ((v217 == v217) match { case true => (-1) }) }), SafeMod[0, 0]]; case false => (Tuple1[3] match { case Tuple1[v536] => ((v536 == v536) match { case true => H1[1] }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[(-1), SafeMod[0, 0]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
