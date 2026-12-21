package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0700:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ({ val v533: Int = 0; 7 } match { case 0 => h2impl((-2), 2); case 1 => (0 / 2); case w734 => n })) })
  def f1(x: Int, y: Int): Int = ((h1model((-2)) match { case 0 => { val v926: Int = 2; 1 }; case 1 => (2 match { case 0 => 3; case 1 => 0; case w565 => 2 }) }) * x)
  def f2(x: Int, y: Int): Int = { val v408: Int = 1; 1 }
  def f3(x: Int, y: Int): Int = f1(((3 <= 2) match { case true => (-2); case false => y }), ((-2) match { case 0 => (2 match { case 0 => 1; case 1 => (-1); case w207 => 0 }); case 1 => x }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), (Tuple1[(Tuple1[0] match { case Tuple1[v533] => ((v533 == v533) match { case true => 7 }) })] match { case Tuple1[0] => H2[(-2), 2]; case Tuple1[1] => SafeDiv[0, 2]; case Tuple1[w734] => N })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((H1[(-2)] match { case 0 => (Tuple1[2] match { case Tuple1[v926] => ((v926 == v926) match { case true => 1 }) }); case 1 => (Tuple1[2] match { case Tuple1[0] => 3; case Tuple1[1] => 0; case Tuple1[w565] => 2 }) }) * X)
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[1] match { case Tuple1[v408] => ((v408 == v408) match { case true => 1 }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F1[H1, ((3 <= 2) match { case true => (-2); case false => Y }), ((-2) match { case 0 => (Tuple1[2] match { case Tuple1[0] => 1; case Tuple1[1] => (-1); case Tuple1[w207] => 0 }); case 1 => X })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[Stuck[(-2)]] match { case Tuple1[y_1] => ((H1[(-2)] match { case 0 => 1; case 1 => 2 }) * Y) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
