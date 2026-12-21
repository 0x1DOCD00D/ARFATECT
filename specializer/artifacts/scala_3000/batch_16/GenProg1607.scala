package arfatect.gen.batch16

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1607:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((1 * 3) + { val v991: Int = 7; 2 })) })
  def f1(x: Int, y: Int): Int = ((0 == 0) match { case true => h1model((1 - 1)); case false => y })
  def f2(x: Int, y: Int): Int = { val v959: Int = 7; (((-1) % 2) % (true match { case true => 3; case false => (-2) })) }
  def f3(x: Int, y: Int): Int = (3 * { val v140: Int = (true match { case true => (-2); case false => (-1) }); x })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((1 * 3) + (Tuple1[7] match { case Tuple1[v991] => ((v991 == v991) match { case true => 2 }) }))] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (0 == 0) match { case true => H1[(1 - 1)]; case false => Y }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[7] match { case Tuple1[v959] => ((v959 == v959) match { case true => SafeMod[SafeMod[(-1), 2], (true match { case true => 3; case false => (-2) })] }) }
  type F3[X <: Int, Y <: Int] = (3 * (Tuple1[(true match { case true => (-2); case false => (-1) })] match { case Tuple1[v140] => X }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 6
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 6]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 6]
  val rtloCheck1 = summon[Resf3_0[0] =:= 6]
  val rtloCheck2 = summon[Resf3_0[1] =:= 6]
  val rtloCheck3 = summon[Resf3_0[4] =:= 6]
