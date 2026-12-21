package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0238_ClosedHoles:
  type LibV1[U <: Int] = (SafeDiv[((U + 9) * 4), 2] - 2)
  type UpModel[X <: Int] <: Int = X match { case 3 => 15787 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 0) match { case true => (((M * 2) + (Y * (-2))) + 3); case false => (((M * 2) - SafeMod[Y, 3]) + 9) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 3, 6]
  val check0 = summon[MainClosedH =:= 63171]
