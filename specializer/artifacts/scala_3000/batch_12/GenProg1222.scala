package arfatect.gen.batch12

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1222:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((false match { case true => 0; case false => (-1) }) match { case 0 => h1model(2); case 1 => (true match { case true => (-1); case false => 2 }); case w305 => 2 })) })
  def f1(x: Int, y: Int): Int = (h1model(f0(7, 1)) match { case 0 => ((2 != 3) match { case true => 0; case false => (-1) }); case 1 => f0((7 / (-2)), (7 match { case 0 => (-1); case 1 => 0 })); case w462 => (2 match { case 0 => f0(2, 0); case 1 => ((-1) % 2) }) })
  def f2(x: Int, y: Int): Int = { val v336: Int = { val v750: Int = 0; x }; 2 }
  def f3(x: Int, y: Int): Int = ((y != (0 match { case 0 => (-1); case 1 => 1; case w914 => 7 })) match { case true => ((0 match { case 0 => 1; case 1 => 2; case w354 => 7 }) + y); case false => x })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[(false match { case true => 0; case false => (-1) })] match { case Tuple1[0] => H1[2]; case Tuple1[1] => (true match { case true => (-1); case false => 2 }); case Tuple1[w305] => 2 })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[F0[H1, 7, 1]]] match { case Tuple1[0] => ((2 != 3) match { case true => 0; case false => (-1) }); case Tuple1[1] => F0[H1, SafeDiv[7, (-2)], (7 match { case 0 => (-1); case 1 => 0 })]; case Tuple1[w462] => (2 match { case 0 => F0[H1, 2, 0]; case 1 => SafeMod[(-1), 2] }) }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[0] match { case Tuple1[v750] => ((v750 == v750) match { case true => X }) })] match { case Tuple1[v336] => 2 }
  type F3[X <: Int, Y <: Int] <: Int = (Y != (Tuple1[0] match { case Tuple1[0] => (-1); case Tuple1[1] => 1; case Tuple1[w914] => 7 })) match { case true => ((Tuple1[0] match { case Tuple1[0] => 1; case Tuple1[1] => 2; case Tuple1[w354] => 7 }) + Y); case false => X }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = (Y != (-1)) match { case true => (1 + Y); case false => 2 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 2]
  val closedCheck1 = summon[F3[0, 1] =:= 2]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 5]
