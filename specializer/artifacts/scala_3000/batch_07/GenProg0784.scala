package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0784:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ({ val v338: Int = (-1); 2 } match { case 0 => a; case 1 => h1model(0) })) })
  def f1(x: Int, y: Int): Int = ({ val v38: Int = (7 % (-2)); { val v317: Int = 7; (-1) } } match { case 0 => 3; case 1 => x; case w148 => ({ val v364: Int = 1; (-1) } match { case 0 => (3 match { case 0 => 1; case 1 => 1; case w356 => 2 }); case 1 => 0; case w340 => ((-2) / 3) }) })
  def f2(x: Int, y: Int): Int = (f1(h2impl(1, (-2)), (3 match { case 0 => 1; case 1 => 3; case w439 => 0 })) % f0(0, y))
  def f3(x: Int, y: Int): Int = f1(2, (((-2) < (-1)) match { case true => { val v225: Int = 0; 7 }; case false => (0 + (-1)) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), ((Tuple1[(-1)] match { case Tuple1[v338] => ((v338 == v338) match { case true => 2 }) }) match { case 0 => A; case 1 => H1[0] })] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[SafeMod[7, (-2)]] match { case Tuple1[v38] => ((v38 == v38) match { case true => (Tuple1[7] match { case Tuple1[v317] => ((v317 == v317) match { case true => (-1) }) }) }) })] match { case Tuple1[0] => 3; case Tuple1[1] => X; case Tuple1[w148] => (Tuple1[(Tuple1[1] match { case Tuple1[v364] => ((v364 == v364) match { case true => (-1) }) })] match { case Tuple1[0] => (Tuple1[3] match { case Tuple1[0] => 1; case Tuple1[1] => 1; case Tuple1[w356] => 2 }); case Tuple1[1] => 0; case Tuple1[w340] => SafeDiv[(-2), 3] }) }
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[F1[H2[1, (-2)], (Tuple1[3] match { case Tuple1[0] => 1; case Tuple1[1] => 3; case Tuple1[w439] => 0 })], F0[H1, 0, Y]]
  type F3[X <: Int, Y <: Int] = F1[2, (((-2) < (-1)) match { case true => (Tuple1[0] match { case Tuple1[v225] => ((v225 == v225) match { case true => 7 }) }); case false => (0 + (-1)) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
