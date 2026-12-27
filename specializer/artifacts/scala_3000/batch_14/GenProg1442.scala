package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1442:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (false match { case true => ((-2) / 0); case false => n })) })
  def f1(x: Int, y: Int): Int = ({ val v679: Int = 7; { val v177: Int = 1; 1 } } % x)
  def f2(x: Int, y: Int): Int = { val v370: Int = (y + 1); { val v539: Int = (true match { case true => 7; case false => 3 }); x } }
  def f3(x: Int, y: Int): Int = ({ val v746: Int = (3 / 1); (-2) } match { case 0 => (((-1) <= 7) match { case true => { val v513: Int = 0; (-1) }; case false => (false match { case true => 3; case false => 1 }) }); case 1 => x })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (false match { case true => SafeDiv[(-2), 0]; case false => N })] }
  type F1[X <: Int, Y <: Int] = SafeMod[(Tuple1[7] match { case Tuple1[v679] => ((v679 == v679) match { case true => (Tuple1[1] match { case Tuple1[v177] => ((v177 == v177) match { case true => 1 }) }) }) }), X]
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(Y + 1)] match { case Tuple1[v370] => ((v370 == v370) match { case true => (Tuple1[(true match { case true => 7; case false => 3 })] match { case Tuple1[v539] => X }) }) }
  type F3[X <: Int, Y <: Int] <: Int = (Tuple1[SafeDiv[3, 1]] match { case Tuple1[v746] => ((v746 == v746) match { case true => (-2) }) }) match { case 0 => (((-1) <= 7) match { case true => (Tuple1[0] match { case Tuple1[v513] => ((v513 == v513) match { case true => (-1) }) }); case false => (false match { case true => 3; case false => 1 }) }); case 1 => X }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Stuck[(-2)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
