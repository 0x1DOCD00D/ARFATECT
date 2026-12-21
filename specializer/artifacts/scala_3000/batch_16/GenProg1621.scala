package arfatect.gen.batch16

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1621:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ({ val v25: Int = (-2); 0 } * (0 + 0))) })
  def f1(x: Int, y: Int): Int = f0(3, { val v360: Int = (1 % 3); (-2) })
  def f2(x: Int, y: Int): Int = (((0 < 7) || (7 == (-2))) match { case true => ((true || false) match { case true => f0(0, 7); case false => (2 match { case 0 => 2; case 1 => 1; case w748 => (-1) }) }); case false => ((7 - 0) * ((-2) % 0)) })
  def f3(x: Int, y: Int): Int = ((((-2) * (-2)) match { case 0 => (false match { case true => 2; case false => 2 }); case 1 => { val v398: Int = 1; 3 }; case w971 => w971 }) match { case 0 => ((7 == 2) match { case true => 0; case false => y }); case 1 => ((true || true) match { case true => { val v862: Int = 3; 1 }; case false => h2impl(3, 7) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((Tuple1[(-2)] match { case Tuple1[v25] => ((v25 == v25) match { case true => 0 }) }) * (0 + 0))] }
  type F1[X <: Int, Y <: Int] = F0[3, (Tuple1[SafeMod[1, 3]] match { case Tuple1[v360] => ((v360 == v360) match { case true => (-2) }) })]
  type F2[X <: Int, Y <: Int] <: Int = ((0 < 7) || (7 == (-2))) match { case true => ((true || false) match { case true => F0[0, 7]; case false => (Tuple1[2] match { case Tuple1[0] => 2; case Tuple1[1] => 1; case Tuple1[w748] => (-1) }) }); case false => ((7 - 0) * SafeMod[(-2), 0]) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (Tuple1[((-2) * (-2))] match { case Tuple1[0] => (false match { case true => 2; case false => 2 }); case Tuple1[1] => (Tuple1[1] match { case Tuple1[v398] => ((v398 == v398) match { case true => 3 }) }); case Tuple1[w971] => w971 }) match { case 0 => ((7 == 2) match { case true => 0; case false => Y }); case 1 => ((true || true) match { case true => (Tuple1[3] match { case Tuple1[v862] => ((v862 == v862) match { case true => 1 }) }); case false => H2[3, 7] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Stuck[4]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
