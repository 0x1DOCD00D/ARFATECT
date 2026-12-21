package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0129:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-1) <= 0) match { case true => ((-2) + (-1)); case false => (false match { case true => 0; case false => 0 }) })) })
  def f1(x: Int, y: Int): Int = { val v75: Int = ((0 == 7) match { case true => { val v609: Int = (-1); (-1) }; case false => (false match { case true => 2; case false => 7 }) }); ((1 + (-1)) - { val v683: Int = 3; 0 }) }
  def f2(x: Int, y: Int): Int = { val v92: Int = 0; { val v398: Int = (0 / 0); (-1) } }
  def f3(x: Int, y: Int): Int = (((7 match { case 0 => 0; case 1 => 7; case w295 => 0 }) + 0) match { case 0 => { val v958: Int = h2impl(2, 0); y }; case 1 => f1((false match { case true => 3; case false => 0 }), { val v563: Int = 1; (-1) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (((-1) <= 0) match { case true => ((-2) + (-1)); case false => (false match { case true => 0; case false => 0 }) })] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[((0 == 7) match { case true => (Tuple1[(-1)] match { case Tuple1[v609] => ((v609 == v609) match { case true => (-1) }) }); case false => (false match { case true => 2; case false => 7 }) })] match { case Tuple1[v75] => ((1 + (-1)) - (Tuple1[3] match { case Tuple1[v683] => ((v683 == v683) match { case true => 0 }) })) }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[0] match { case Tuple1[v92] => ((v92 == v92) match { case true => (Tuple1[SafeDiv[0, 0]] match { case Tuple1[v398] => ((v398 == v398) match { case true => (-1) }) }) }) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((Tuple1[7] match { case Tuple1[0] => 0; case Tuple1[1] => 7; case Tuple1[w295] => 0 }) + 0) match { case 0 => (Tuple1[H2[2, 0]] match { case Tuple1[v958] => ((v958 == v958) match { case true => Y }) }); case 1 => F1[(false match { case true => 3; case false => 0 }), (Tuple1[1] match { case Tuple1[v563] => ((v563 == v563) match { case true => (-1) }) })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[2, 0]] match { case Tuple1[v958_1] => ((v958_1 == v958_1) match { case true => Y }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 4]
