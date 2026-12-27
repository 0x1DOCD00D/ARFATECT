package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0849:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((1 / 0) match { case 0 => (0 - 7); case 1 => (true match { case true => (-1); case false => (-2) }); case w819 => (true match { case true => 2; case false => (-2) }) })) })
  def f1(x: Int, y: Int): Int = ({ val v667: Int = (false match { case true => 7; case false => 0 }); { val v266: Int = 0; 0 } } % y)
  def f2(x: Int, y: Int): Int = ({ val v234: Int = 2; 2 } % ((!true) match { case true => y; case false => (1 match { case 0 => 1; case 1 => 0; case w817 => 0 }) }))
  def f3(x: Int, y: Int): Int = ({ val v114: Int = ((-1) % 7); (3 match { case 0 => 7; case 1 => 1; case w445 => 3 }) } match { case 0 => x; case 1 => ((false match { case true => 0; case false => 1 }) / ((-2) % 0)); case w284 => h2impl(y, y) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[SafeDiv[1, 0]] match { case Tuple1[0] => (0 - 7); case Tuple1[1] => (true match { case true => (-1); case false => (-2) }); case Tuple1[w819] => (true match { case true => 2; case false => (-2) }) })] }
  type F1[X <: Int, Y <: Int] = SafeMod[(Tuple1[(false match { case true => 7; case false => 0 })] match { case Tuple1[v667] => (Tuple1[0] match { case Tuple1[v266] => ((v266 == v266) match { case true => 0 }) }) }), Y]
  type F2[X <: Int, Y <: Int] = SafeMod[(Tuple1[2] match { case Tuple1[v234] => ((v234 == v234) match { case true => 2 }) }), (![true] match { case true => Y; case false => (Tuple1[1] match { case Tuple1[0] => 1; case Tuple1[1] => 0; case Tuple1[w817] => 0 }) })]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[SafeMod[(-1), 7]] match { case Tuple1[v114] => ((v114 == v114) match { case true => (Tuple1[3] match { case Tuple1[0] => 7; case Tuple1[1] => 1; case Tuple1[w445] => 3 }) }) })] match { case Tuple1[0] => X; case Tuple1[1] => SafeDiv[(false match { case true => 0; case false => 1 }), SafeMod[(-2), 0]]; case Tuple1[w284] => H2[Y, Y] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[Y, Y]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 2]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 2]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-4)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 8]
