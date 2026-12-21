package arfatect.gen.batch09

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0968:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = ((x == (true match { case true => (-2); case false => 1 })) match { case true => (3 / (3 + (-2))); case false => { val v349: Int = 0; x } })
  def f2(x: Int, y: Int): Int = (((-2) match { case 0 => (0 / 3); case 1 => (0 + 2); case w340 => (3 / (-1)) }) % (x match { case 0 => (-2); case 1 => { val v860: Int = 0; (-1) }; case w453 => 0 }))
  def f3(x: Int, y: Int): Int = { val v773: Int = h2impl({ val v130: Int = 7; (-1) }, 2); h1model(h1model(0)) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] <: Int = (X == (true match { case true => (-2); case false => 1 })) match { case true => SafeDiv[3, (3 + (-2))]; case false => (Tuple1[0] match { case Tuple1[v349] => ((v349 == v349) match { case true => X }) }) }
  type F2[X <: Int, Y <: Int] = SafeMod[(Tuple1[(-2)] match { case Tuple1[0] => SafeDiv[0, 3]; case Tuple1[1] => (0 + 2); case Tuple1[w340] => SafeDiv[3, (-1)] }), (Tuple1[X] match { case Tuple1[0] => (-2); case Tuple1[1] => (Tuple1[0] match { case Tuple1[v860] => ((v860 == v860) match { case true => (-1) }) }); case Tuple1[w453] => 0 })]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[(Tuple1[7] match { case Tuple1[v130] => ((v130 == v130) match { case true => (-1) }) }), 2]] match { case Tuple1[v773] => ((v773 == v773) match { case true => H1[H1[0]] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[(-1), 2]] match { case Tuple1[v773_1] => ((v773_1 == v773_1) match { case true => H1[H1[0]] }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
