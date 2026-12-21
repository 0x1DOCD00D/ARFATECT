package arfatect.gen.batch12

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1283:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 1) })
  def f1(x: Int, y: Int): Int = (({ val v544: Int = 7; 0 } match { case 0 => (-2); case 1 => y; case w959 => h1model(0) }) * y)
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = (({ val v174: Int = 3; (-2) } / y) match { case 0 => 1; case 1 => (-2); case w342 => (h2impl(3, (-2)) match { case 0 => (0 + 2); case 1 => (0 match { case 0 => 0; case 1 => 7; case w443 => (-1) }) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 1] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[(Tuple1[7] match { case Tuple1[v544] => ((v544 == v544) match { case true => 0 }) })] match { case Tuple1[0] => (-2); case Tuple1[1] => Y; case Tuple1[w959] => H1[0] }) * Y)
  type F2[X <: Int, Y <: Int] = X
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[(Tuple1[3] match { case Tuple1[v174] => ((v174 == v174) match { case true => (-2) }) }), Y]] match { case Tuple1[0] => 1; case Tuple1[1] => (-2); case Tuple1[w342] => (H2[3, (-2)] match { case 0 => (0 + 2); case 1 => (Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => 7; case Tuple1[w443] => (-1) }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[(-2), Y]] match { case Tuple1[0] => 1; case Tuple1[1] => (-2); case Tuple1[w342_1] => (H2[3, (-2)] match { case 0 => 2; case 1 => 0 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 1]
