package arfatect.gen.batch05

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0547:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = (({ val v511: Int = 0; 3 } != (true match { case true => 1; case false => 1 })) match { case true => h2impl({ val v363: Int = (-2); 2 }, f0(0, 0)); case false => x })
  def f2(x: Int, y: Int): Int = (((1 <= (-1)) match { case true => h1model(1); case false => 0 }) + (x * (-1)))
  def f3(x: Int, y: Int): Int = (2 match { case 0 => ((!true) match { case true => (2 match { case 0 => 1; case 1 => 7; case w201 => (-2) }); case false => (false match { case true => 1; case false => 2 }) }); case 1 => 7; case w362 => h2impl(w362, (true match { case true => 0; case false => 1 })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((Tuple1[0] match { case Tuple1[v511] => ((v511 == v511) match { case true => 3 }) }) != (true match { case true => 1; case false => 1 })) match { case true => H2[(Tuple1[(-2)] match { case Tuple1[v363] => ((v363 == v363) match { case true => 2 }) }), F0[0, 0]]; case false => X }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (((1 <= (-1)) match { case true => H1[1]; case false => 0 }) + (X * (-1)))
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[2] match { case Tuple1[0] => (![true] match { case true => (Tuple1[2] match { case Tuple1[0] => 1; case Tuple1[1] => 7; case Tuple1[w201] => (-2) }); case false => (false match { case true => 1; case false => 2 }) }); case Tuple1[1] => 7; case Tuple1[w362] => H2[w362, (true match { case true => 0; case false => 1 })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[2, 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 6]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 6]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 6]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 6]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 6]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 6]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 6]
