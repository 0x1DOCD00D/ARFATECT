package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0228_ClosedHoles:
  type LibV1[U <: Int] = (SafeDiv[((U + 8) * 4), 2] - (-5))
  type UpModel[X <: Int] <: Int = X match { case 1 => 3775 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 19) match { case true => (((M * 3) + (Y * (-2))) + 9); case false => (((M * 2) - SafeMod[Y, 2]) + 4) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 1, (-6)]
  val check0 = summon[MainClosedH =:= 22734]
