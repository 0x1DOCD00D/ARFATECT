package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1326:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 != 7) match { case true => a; case false => 7 })) })
  def f1(x: Int, y: Int): Int = { val v152: Int = f0((true match { case true => (-2); case false => (-2) }), (7 % 1)); { val v326: Int = 2; f0(1, (-2)) } }
  def f2(x: Int, y: Int): Int = (y match { case 0 => x; case 1 => h1model((-1)); case w469 => (((-1) != 0) match { case true => (7 - (-2)); case false => (0 match { case 0 => 7; case 1 => 1; case w995 => 2 }) }) })
  def f3(x: Int, y: Int): Int = ((y != (false match { case true => 3; case false => (-1) })) match { case true => ((!true) match { case true => f0(7, 0); case false => x }); case false => f0((true match { case true => 7; case false => (-2) }), (0 + (-2))) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((0 != 7) match { case true => A; case false => 7 })] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[F0[(true match { case true => (-2); case false => (-2) }), SafeMod[7, 1]]] match { case Tuple1[v152] => ((v152 == v152) match { case true => (Tuple1[2] match { case Tuple1[v326] => ((v326 == v326) match { case true => F0[1, (-2)] }) }) }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => X; case Tuple1[1] => H1[(-1)]; case Tuple1[w469] => (((-1) != 0) match { case true => (7 - (-2)); case false => (Tuple1[0] match { case Tuple1[0] => 7; case Tuple1[1] => 1; case Tuple1[w995] => 2 }) }) }
  type F3[X <: Int, Y <: Int] <: Int = (Y != (false match { case true => 3; case false => (-1) })) match { case true => (![true] match { case true => F0[7, 0]; case false => X }); case false => F0[(true match { case true => 7; case false => (-2) }), (0 + (-2))] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = (Y != (-1)) match { case true => 2; case false => (-2) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
