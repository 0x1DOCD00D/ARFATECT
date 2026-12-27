package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0204_ClosedHoles:
  type LibV1[U <: Int] = (SafeDiv[((U + 14) * 3), 3] - 1)
  type UpModel[X <: Int] <: Int = X match { case 12 => 971 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 5) match { case true => (((M * (-1)) + (Y * 2)) + 6); case false => (((M * 1) - SafeMod[Y, 2]) + 1) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 12, (-4)]
  val check0 = summon[MainClosedH =:= (-986)]
