package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1550:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (-2)) })
  def f1(x: Int, y: Int): Int = f0(f0(x, f0(1, 3)), ((false match { case true => 0; case false => 0 }) match { case 0 => (true match { case true => (-1); case false => 2 }); case 1 => x; case w74 => (1 match { case 0 => 0; case 1 => (-2); case w282 => 0 }) }))
  def f2(x: Int, y: Int): Int = ((3 != x) match { case true => h1model((0 % (-2))); case false => (false match { case true => f1(1, 1); case false => (0 match { case 0 => (-2); case 1 => 7 }) }) })
  def f3(x: Int, y: Int): Int = ((y + ((-1) * (-2))) match { case 0 => y; case 1 => 1 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (-2)] }
  type F1[X <: Int, Y <: Int] = F0[F0[X, F0[1, 3]], (Tuple1[(false match { case true => 0; case false => 0 })] match { case Tuple1[0] => (true match { case true => (-1); case false => 2 }); case Tuple1[1] => X; case Tuple1[w74] => (Tuple1[1] match { case Tuple1[0] => 0; case Tuple1[1] => (-2); case Tuple1[w282] => 0 }) })]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (3 != X) match { case true => H1[SafeMod[0, (-2)]]; case false => (false match { case true => F1[1, 1]; case false => (0 match { case 0 => (-2); case 1 => 7 }) }) }
  type F3[X <: Int, Y <: Int] <: Int = (Y + ((-1) * (-2))) match { case 0 => Y; case 1 => 1 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = (Y + 2) match { case 0 => Y; case 1 => 1 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
