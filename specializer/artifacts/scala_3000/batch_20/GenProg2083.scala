package arfatect.gen.batch20

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2083:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v868: Int = 0; ((-2) * 3) }) })
  def f1(x: Int, y: Int): Int = f0(x, { val v983: Int = (3 - 3); (3 match { case 0 => 0; case 1 => (-2); case w121 => 3 }) })
  def f2(x: Int, y: Int): Int = h2impl(h1model((true match { case true => (-1); case false => (-1) })), y)
  def f3(x: Int, y: Int): Int = ({ val v547: Int = { val v178: Int = 0; 0 }; x } % f2({ val v973: Int = 2; (-1) }, x))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[0] match { case Tuple1[v868] => ((v868 == v868) match { case true => ((-2) * 3) }) })] }
  type F1[X <: Int, Y <: Int] = F0[X, (Tuple1[(3 - 3)] match { case Tuple1[v983] => ((v983 == v983) match { case true => (Tuple1[3] match { case Tuple1[0] => 0; case Tuple1[1] => (-2); case Tuple1[w121] => 3 }) }) })]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[H1[(true match { case true => (-1); case false => (-1) })], Y]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[(Tuple1[(Tuple1[0] match { case Tuple1[v178] => ((v178 == v178) match { case true => 0 }) })] match { case Tuple1[v547] => X }), F2[H1, H2, (Tuple1[2] match { case Tuple1[v973] => ((v973 == v973) match { case true => (-1) }) }), X]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = SafeMod[2, H2[H1[(-1)], 2]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= 2]
