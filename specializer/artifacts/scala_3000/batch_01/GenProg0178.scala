package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0178:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v320: Int = n; ((-2) - 3) }) })
  def f1(x: Int, y: Int): Int = (((7 < (-2)) match { case true => 0; case false => 1 }) - { val v723: Int = y; (false match { case true => 3; case false => 3 }) })
  def f2(x: Int, y: Int): Int = ((7 != (0 - 0)) match { case true => ({ val v128: Int = (-2); (-2) } match { case 0 => f1(7, 3); case 1 => x; case w617 => (7 + 0) }); case false => h2impl(((-2) match { case 0 => 0; case 1 => 0; case w25 => 7 }), (true match { case true => 7; case false => 3 })) })
  def f3(x: Int, y: Int): Int = (((2 < 2) match { case true => (false match { case true => 7; case false => (-1) }); case false => { val v468: Int = 0; (-1) } }) match { case 0 => 7; case 1 => y; case w832 => y })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[N] match { case Tuple1[v320] => ((-2) - 3) })] }
  type F1[X <: Int, Y <: Int] = (((7 < (-2)) match { case true => 0; case false => 1 }) - (Tuple1[Y] match { case Tuple1[v723] => (false match { case true => 3; case false => 3 }) }))
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (7 != (0 - 0)) match { case true => (Tuple1[(Tuple1[(-2)] match { case Tuple1[v128] => ((v128 == v128) match { case true => (-2) }) })] match { case Tuple1[0] => F1[7, 3]; case Tuple1[1] => X; case Tuple1[w617] => (7 + 0) }); case false => H2[(Tuple1[(-2)] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w25] => 7 }), (true match { case true => 7; case false => 3 })] }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[((2 < 2) match { case true => (false match { case true => 7; case false => (-1) }); case false => (Tuple1[0] match { case Tuple1[v468] => ((v468 == v468) match { case true => (-1) }) }) })] match { case Tuple1[0] => 7; case Tuple1[1] => Y; case Tuple1[w832] => Y }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Y
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 1]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
