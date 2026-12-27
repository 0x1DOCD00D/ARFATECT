package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2656:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h2impl(2, 0) % (-1))) })
  def f1(x: Int, y: Int): Int = f0(y, y)
  def f2(x: Int, y: Int): Int = (((3 * (-2)) != 1) match { case true => { val v78: Int = h2impl((-1), (-1)); 2 }; case false => h1model((2 / (-1))) })
  def f3(x: Int, y: Int): Int = (y match { case 0 => ((!true) match { case true => { val v647: Int = (-2); 2 }; case false => h2impl(0, 7) }); case 1 => (0 % (0 % (-2))); case w778 => f0((-2), (true match { case true => (-2); case false => 7 })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), SafeMod[H2[2, 0], (-1)]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H2, Y, Y]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((3 * (-2)) != 1) match { case true => (Tuple1[H2[(-1), (-1)]] match { case Tuple1[v78] => ((v78 == v78) match { case true => 2 }) }); case false => H1[SafeDiv[2, (-1)]] }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => (![true] match { case true => (Tuple1[(-2)] match { case Tuple1[v647] => ((v647 == v647) match { case true => 2 }) }); case false => H2[0, 7] }); case Tuple1[1] => SafeMod[0, SafeMod[0, (-2)]]; case Tuple1[w778] => F0[H2, (-2), (true match { case true => (-2); case false => 7 })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => H2[0, 7]; case Tuple1[1] => SafeMod[0, 0]; case Tuple1[w778_1] => (-2) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-7)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-2)]
