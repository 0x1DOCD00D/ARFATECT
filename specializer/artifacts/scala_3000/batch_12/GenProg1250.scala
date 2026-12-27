package arfatect.gen.batch12

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1250:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v487: Int = { val v342: Int = 0; 7 }; h1model(2) }) })
  def f1(x: Int, y: Int): Int = h1model(((0 % 0) match { case 0 => f0(1, (-2)); case 1 => 1; case w610 => (true match { case true => (-2); case false => (-2) }) }))
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = f2(f2((-1), ((-1) % 0)), ({ val v672: Int = 0; 2 } + ((-1) % (-1))))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[(Tuple1[0] match { case Tuple1[v342] => ((v342 == v342) match { case true => 7 }) })] match { case Tuple1[v487] => H1[2] })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(Tuple1[SafeMod[0, 0]] match { case Tuple1[0] => F0[H1, 1, (-2)]; case Tuple1[1] => 1; case Tuple1[w610] => (true match { case true => (-2); case false => (-2) }) })]
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] = F2[F2[(-1), SafeMod[(-1), 0]], ((Tuple1[0] match { case Tuple1[v672] => ((v672 == v672) match { case true => 2 }) }) + SafeMod[(-1), (-1)])]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[(Tuple1[SafeMod[(-1), 0]] match { case Tuple1[y_1] => ((y_1 == y_1) match { case true => y_1 }) })] match { case Tuple1[x_2] => 2 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
