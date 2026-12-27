package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0239_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U < 0) match { case true => (U + 2); case false => ((U < 13) match { case true => ((U * 3) - 1); case false => (SafeDiv[U, 4] + 7) }) }
  type UpModel[X <: Int] <: Int = X match { case 2 => 3491 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 11) match { case true => (((M * 2) + (Y * 2)) + 1); case false => (((M * 2) - SafeMod[Y, 2]) + 5) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 2, (-1)]
  val check0 = summon[MainClosedH =:= 1757]
