package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2479:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (-2)) })
  def f1(x: Int, y: Int): Int = ((-1) / (f0(7, 0) match { case 0 => y; case 1 => h1model(0); case w966 => w966 }))
  def f2(x: Int, y: Int): Int = h1model((((-1) == (-1)) match { case true => x; case false => (1 / 2) }))
  def f3(x: Int, y: Int): Int = (((7 != 3) match { case true => 0; case false => h1model(3) }) match { case 0 => { val v125: Int = ((-1) * 0); x }; case 1 => ((0 != 2) match { case true => (7 match { case 0 => 0; case 1 => (-1); case w672 => 1 }); case false => (-1) }); case w890 => 0 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (-2)] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(-1), (Tuple1[F0[7, 0]] match { case Tuple1[0] => Y; case Tuple1[1] => H1[0]; case Tuple1[w966] => w966 })]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(((-1) == (-1)) match { case true => X; case false => SafeDiv[1, 2] })]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((7 != 3) match { case true => 0; case false => H1[3] })] match { case Tuple1[0] => (Tuple1[((-1) * 0)] match { case Tuple1[v125] => ((v125 == v125) match { case true => X }) }); case Tuple1[1] => ((0 != 2) match { case true => (Tuple1[7] match { case Tuple1[0] => 0; case Tuple1[1] => (-1); case Tuple1[w672] => 1 }); case false => (-1) }); case Tuple1[w890] => 0 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
