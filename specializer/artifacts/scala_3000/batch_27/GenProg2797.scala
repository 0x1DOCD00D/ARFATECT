package arfatect.gen.batch27

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2797:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((2 < 0) match { case true => (7 match { case 0 => 2; case 1 => 0; case w996 => 3 }); case false => h1model(0) })) })
  def f1(x: Int, y: Int): Int = (((0 < (-1)) match { case true => 0; case false => 0 }) match { case 0 => ((0 * 1) % h2impl(1, (-1))); case 1 => (x * (false match { case true => 2; case false => 0 })); case w865 => ((0 match { case 0 => 0; case 1 => 3; case w185 => 3 }) - (true match { case true => 2; case false => 3 })) })
  def f2(x: Int, y: Int): Int = (h1model(x) match { case 0 => ((1 + 7) / { val v114: Int = 0; 0 }); case 1 => x; case w702 => w702 })
  def f3(x: Int, y: Int): Int = f0((x % y), h1model(x))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), ((2 < 0) match { case true => (Tuple1[7] match { case Tuple1[0] => 2; case Tuple1[1] => 0; case Tuple1[w996] => 3 }); case false => H1[0] })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((0 < (-1)) match { case true => 0; case false => 0 })] match { case Tuple1[0] => SafeMod[(0 * 1), H2[1, (-1)]]; case Tuple1[1] => (X * (false match { case true => 2; case false => 0 })); case Tuple1[w865] => ((Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => 3; case Tuple1[w185] => 3 }) - (true match { case true => 2; case false => 3 })) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[X]] match { case Tuple1[0] => SafeDiv[(1 + 7), (Tuple1[0] match { case Tuple1[v114] => ((v114 == v114) match { case true => 0 }) })]; case Tuple1[1] => X; case Tuple1[w702] => w702 }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, SafeMod[X, Y], H1[X]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[SafeMod[2, Y]] match { case Tuple1[n_1] => ((n_1 == n_1) match { case true => (Tuple1[H1[2]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => ((n_1 <= 0) match { case true => a_2; case false => Resf0_0[H1, (n_1 - 1), H1[0]] }) }) }) }) }
  type Resf0_0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[H1, (N - 1), H1[0]] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-3)]
