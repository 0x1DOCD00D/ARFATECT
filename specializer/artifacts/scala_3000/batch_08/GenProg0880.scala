package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0880:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((2 / 2) + { val v249: Int = 2; 1 })) })
  def f1(x: Int, y: Int): Int = ((f0(0, 7) <= { val v470: Int = 0; 0 }) match { case true => 3; case false => ({ val v975: Int = 1; 0 } / ((-1) % 2)) })
  def f2(x: Int, y: Int): Int = ((!(true || true)) match { case true => { val v965: Int = 0; { val v590: Int = 0; 7 } }; case false => (y + { val v708: Int = 2; 2 }) })
  def f3(x: Int, y: Int): Int = ((-1) match { case 0 => (f1(1, 7) match { case 0 => (1 match { case 0 => 0; case 1 => 3; case w975 => 7 }); case 1 => (2 match { case 0 => 2; case 1 => 0; case w944 => (-1) }); case w141 => y }); case 1 => { val v922: Int = (2 match { case 0 => 0; case 1 => 2; case w471 => (-1) }); 1 }; case w556 => 7 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (SafeDiv[2, 2] + (Tuple1[2] match { case Tuple1[v249] => ((v249 == v249) match { case true => 1 }) }))] }
  type F1[X <: Int, Y <: Int] <: Int = (F0[0, 7] <= (Tuple1[0] match { case Tuple1[v470] => ((v470 == v470) match { case true => 0 }) })) match { case true => 3; case false => SafeDiv[(Tuple1[1] match { case Tuple1[v975] => ((v975 == v975) match { case true => 0 }) }), SafeMod[(-1), 2]] }
  type F2[X <: Int, Y <: Int] <: Int = ![(true || true)] match { case true => (Tuple1[0] match { case Tuple1[v965] => ((v965 == v965) match { case true => (Tuple1[0] match { case Tuple1[v590] => ((v590 == v590) match { case true => 7 }) }) }) }); case false => (Y + (Tuple1[2] match { case Tuple1[v708] => ((v708 == v708) match { case true => 2 }) })) }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[(-1)] match { case Tuple1[0] => (Tuple1[F1[1, 7]] match { case Tuple1[0] => (Tuple1[1] match { case Tuple1[0] => 0; case Tuple1[1] => 3; case Tuple1[w975] => 7 }); case Tuple1[1] => (Tuple1[2] match { case Tuple1[0] => 2; case Tuple1[1] => 0; case Tuple1[w944] => (-1) }); case Tuple1[w141] => Y }); case Tuple1[1] => (Tuple1[(Tuple1[2] match { case Tuple1[0] => 0; case Tuple1[1] => 2; case Tuple1[w471] => (-1) })] match { case Tuple1[v922] => 1 }); case Tuple1[w556] => 7 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 7
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 7]
  val closedCheck1 = summon[F3[0, 1] =:= 7]
  val closedCheck2 = summon[F3[2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[4] =:= 7]
