package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0786:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v153: Int = { val v744: Int = 2; 0 }; (1 match { case 0 => 1; case 1 => (-1) }) }) })
  def f1(x: Int, y: Int): Int = ((f0(0, 2) <= h1model((-1))) match { case true => { val v182: Int = x; h2impl(3, (-2)) }; case false => (((-2) != (-2)) match { case true => (0 % (-1)); case false => f0(3, 0) }) })
  def f2(x: Int, y: Int): Int = (h1model(1) * { val v572: Int = y; h1model(7) })
  def f3(x: Int, y: Int): Int = (h1model(h1model(2)) match { case 0 => h1model(0); case 1 => ({ val v127: Int = (-2); 1 } % ((-1) / 0)); case w267 => (0 match { case 0 => f1(2, 0); case 1 => 1; case w475 => w267 }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(Tuple1[2] match { case Tuple1[v744] => ((v744 == v744) match { case true => 0 }) })] match { case Tuple1[v153] => (1 match { case 0 => 1; case 1 => (-1) }) })] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (F0[0, 2] <= H1[(-1)]) match { case true => (Tuple1[X] match { case Tuple1[v182] => H2[3, (-2)] }); case false => (((-2) != (-2)) match { case true => SafeMod[0, (-1)]; case false => F0[3, 0] }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (H1[1] * (Tuple1[Y] match { case Tuple1[v572] => H1[7] }))
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[H1[2]]] match { case Tuple1[0] => H1[0]; case Tuple1[1] => SafeMod[(Tuple1[(-2)] match { case Tuple1[v127] => ((v127 == v127) match { case true => 1 }) }), SafeDiv[(-1), 0]]; case Tuple1[w267] => (Tuple1[0] match { case Tuple1[0] => F1[H1, H2, 2, 0]; case Tuple1[1] => 1; case Tuple1[w475] => w267 }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[H1[2]]] match { case Tuple1[0] => H1[0]; case Tuple1[1] => SafeMod[1, SafeDiv[(-1), 0]]; case Tuple1[w267_1] => ((2 <= H1[(-1)]) match { case true => H2[3, (-2)]; case false => (-1) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= (-1)]
