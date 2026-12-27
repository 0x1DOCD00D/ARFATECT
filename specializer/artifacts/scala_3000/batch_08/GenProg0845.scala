package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0845:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = (((false || false) match { case true => x; case false => x }) % { val v651: Int = h1model(0); 3 })
  def f2(x: Int, y: Int): Int = { val v652: Int = h1model(((-2) + 1)); ((7 == 0) match { case true => (false match { case true => 1; case false => 0 }); case false => 1 }) }
  def f3(x: Int, y: Int): Int = ((y == x) match { case true => (y + (false match { case true => (-2); case false => 2 })); case false => h2impl(y, (true match { case true => 7; case false => 0 })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[((false || false) match { case true => X; case false => X }), (Tuple1[H1[0]] match { case Tuple1[v651] => ((v651 == v651) match { case true => 3 }) })]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[((-2) + 1)]] match { case Tuple1[v652] => ((v652 == v652) match { case true => ((7 == 0) match { case true => (false match { case true => 1; case false => 0 }); case false => 1 }) }) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (Y == X) match { case true => (Y + (false match { case true => (-2); case false => 2 })); case false => H2[Y, (true match { case true => 7; case false => 0 })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = (Y == 2) match { case true => (Y + 2); case false => H2[Y, 7] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-4)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-4)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-4)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-13)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-7)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-4)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 5]
