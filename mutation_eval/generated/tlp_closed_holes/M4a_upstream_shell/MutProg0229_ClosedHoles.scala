package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0229_ClosedHoles:
  type LibV1[U <: Int] = (SafeDiv[((U + 8) * 4), 3] - 4)
  type UpModel[X <: Int] <: Int = X match { case 11 => 12576 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 16) match { case true => (((M * 3) + (Y * 2)) + 6); case false => (((M * 2) - SafeMod[Y, 3]) + 9) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 11, (-2)]
  val check0 = summon[MainClosedH =:= 50324]
