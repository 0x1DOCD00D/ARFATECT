package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0205_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U < 1) match { case true => (U + 2); case false => ((U < 8) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 4] + 9) }) }
  type UpModel[X <: Int] <: Int = X match { case 1 => 734 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 9) match { case true => (((M * (-1)) + (Y * (-2))) + 6); case false => (((M * 1) - SafeMod[Y, 3]) + 7) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 1, 0]
  val check0 = summon[MainClosedH =:= (-186)]
