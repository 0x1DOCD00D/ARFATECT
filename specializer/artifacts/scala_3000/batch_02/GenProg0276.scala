package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0276:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = (((7 / 3) < { val v798: Int = (-2); 0 }) match { case true => ((true match { case true => 1; case false => 0 }) / (7 % 1)); case false => f0((true match { case true => 7; case false => 7 }), 7) })
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = ({ val v19: Int = h1model(7); y } match { case 0 => f2(f1(7, 3), y); case 1 => { val v472: Int = ((-1) match { case 0 => 0; case 1 => (-2) }); h2impl(1, 1) }; case w165 => y })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] <: Int = (SafeDiv[7, 3] < (Tuple1[(-2)] match { case Tuple1[v798] => ((v798 == v798) match { case true => 0 }) })) match { case true => SafeDiv[(true match { case true => 1; case false => 0 }), SafeMod[7, 1]]; case false => F0[(true match { case true => 7; case false => 7 }), 7] }
  type F2[X <: Int, Y <: Int] = Y
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H1[7]] match { case Tuple1[v19] => ((v19 == v19) match { case true => Y }) })] match { case Tuple1[0] => F2[F1[7, 3], Y]; case Tuple1[1] => (Tuple1[((-1) match { case 0 => 0; case 1 => (-2) })] match { case Tuple1[v472] => H2[1, 1] }); case Tuple1[w165] => Y }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H1[7]] match { case Tuple1[v19_1] => ((v19_1 == v19_1) match { case true => Y }) })] match { case Tuple1[0] => Y; case Tuple1[1] => (Tuple1[Stuck[(-1)]] match { case Tuple1[v472_2] => H2[1, 1] }); case Tuple1[w165_3] => Y }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
