package arfatect.gen.batch29

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2959:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 7) })
  def f1(x: Int, y: Int): Int = { val v996: Int = ({ val v139: Int = 1; 0 } * { val v249: Int = 1; 1 }); (-1) }
  def f2(x: Int, y: Int): Int = h2impl(f0({ val v799: Int = 2; 7 }, h1model(0)), f1(x, (false match { case true => 3; case false => (-1) })))
  def f3(x: Int, y: Int): Int = (f0((-2), { val v887: Int = 3; 0 }) % h1model((true match { case true => 7; case false => (-2) })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 7] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[((Tuple1[1] match { case Tuple1[v139] => ((v139 == v139) match { case true => 0 }) }) * (Tuple1[1] match { case Tuple1[v249] => ((v249 == v249) match { case true => 1 }) }))] match { case Tuple1[v996] => ((v996 == v996) match { case true => (-1) }) }
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[F0[(Tuple1[2] match { case Tuple1[v799] => ((v799 == v799) match { case true => 7 }) }), H1[0]], F1[X, (false match { case true => 3; case false => (-1) })]]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[F0[(-2), (Tuple1[3] match { case Tuple1[v887] => ((v887 == v887) match { case true => 0 }) })], H1[(true match { case true => 7; case false => (-2) })]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = SafeMod[0, H1[7]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
