package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2458:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model(7) match { case 0 => 3; case 1 => { val v912: Int = 2; 3 }; case w330 => 2 })) })
  def f1(x: Int, y: Int): Int = (h1model((0 / 0)) match { case 0 => h1model(h1model((-2))); case 1 => x; case w141 => { val v47: Int = w141; (true match { case true => (-2); case false => (-2) }) } })
  def f2(x: Int, y: Int): Int = (h2impl({ val v527: Int = 0; 7 }, x) % (y match { case 0 => ((-1) % (-1)); case 1 => (7 + 0) }))
  def f3(x: Int, y: Int): Int = h1model(((0 + 0) - 1))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[H1[7]] match { case Tuple1[0] => 3; case Tuple1[1] => (Tuple1[2] match { case Tuple1[v912] => ((v912 == v912) match { case true => 3 }) }); case Tuple1[w330] => 2 })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[SafeDiv[0, 0]]] match { case Tuple1[0] => H1[H1[(-2)]]; case Tuple1[1] => X; case Tuple1[w141] => (Tuple1[w141] match { case Tuple1[v47] => (true match { case true => (-2); case false => (-2) }) }) }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[H2[(Tuple1[0] match { case Tuple1[v527] => ((v527 == v527) match { case true => 7 }) }), X], (Y match { case 0 => SafeMod[(-1), (-1)]; case 1 => (7 + 0) })]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[((0 + 0) - 1)]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[(-1)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-2)]
