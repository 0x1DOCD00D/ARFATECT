package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1171:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ({ val v537: Int = 0; (-1) } / (0 match { case 0 => 2; case 1 => 3; case w652 => 3 }))) })
  def f1(x: Int, y: Int): Int = (({ val v429: Int = (-1); 1 } match { case 0 => ((-2) - 7); case 1 => (false match { case true => 2; case false => 3 }); case w432 => x }) % x)
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = f2(y, (y match { case 0 => ((-2) / 1); case 1 => 1; case w903 => x }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeDiv[(Tuple1[0] match { case Tuple1[v537] => ((v537 == v537) match { case true => (-1) }) }), (Tuple1[0] match { case Tuple1[0] => 2; case Tuple1[1] => 3; case Tuple1[w652] => 3 })]] }
  type F1[X <: Int, Y <: Int] = SafeMod[(Tuple1[(Tuple1[(-1)] match { case Tuple1[v429] => ((v429 == v429) match { case true => 1 }) })] match { case Tuple1[0] => ((-2) - 7); case Tuple1[1] => (false match { case true => 2; case false => 3 }); case Tuple1[w432] => X }), X]
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] = F2[Y, (Tuple1[Y] match { case Tuple1[0] => SafeDiv[(-2), 1]; case Tuple1[1] => 1; case Tuple1[w903] => X })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[(Tuple1[Y] match { case Tuple1[0] => (-2); case Tuple1[1] => 1; case Tuple1[w903_1] => 2 })] match { case Tuple1[y_2] => y_2 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 1]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
