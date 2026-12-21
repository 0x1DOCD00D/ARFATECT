package arfatect.gen.batch05

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0568:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(0)) })
  def f1(x: Int, y: Int): Int = ((7 % f0(3, (-1))) match { case 0 => f0(f0((-1), 2), ((-2) match { case 0 => 0; case 1 => 0 })); case 1 => y; case w731 => x })
  def f2(x: Int, y: Int): Int = ((y * h2impl((-2), 3)) - (((-1) % 2) match { case 0 => 0; case 1 => h2impl(1, 7) }))
  def f3(x: Int, y: Int): Int = ({ val v481: Int = x; { val v698: Int = (-1); 0 } } match { case 0 => y; case 1 => x; case w430 => { val v693: Int = (3 match { case 0 => 1; case 1 => 3; case w264 => 3 }); f2(0, (-1)) } })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[0]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[SafeMod[7, F0[H1, 3, (-1)]]] match { case Tuple1[0] => F0[H1, F0[H1, (-1), 2], ((-2) match { case 0 => 0; case 1 => 0 })]; case Tuple1[1] => Y; case Tuple1[w731] => X }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((Y * H2[(-2), 3]) - (SafeMod[(-1), 2] match { case 0 => 0; case 1 => H2[1, 7] }))
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[X] match { case Tuple1[v481] => (Tuple1[(-1)] match { case Tuple1[v698] => ((v698 == v698) match { case true => 0 }) }) })] match { case Tuple1[0] => Y; case Tuple1[1] => X; case Tuple1[w430] => (Tuple1[(Tuple1[3] match { case Tuple1[0] => 1; case Tuple1[1] => 3; case Tuple1[w264] => 3 })] match { case Tuple1[v693] => F2[H2, 0, (-1)] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Y
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
