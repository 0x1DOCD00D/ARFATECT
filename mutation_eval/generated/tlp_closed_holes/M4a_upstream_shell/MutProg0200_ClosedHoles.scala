package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0200_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U > 24) match { case true => ((U * 3) - 8); case false => ((U * 1) + 10) }
  type UpModel[X <: Int] <: Int = X match { case 10 => 2712 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 8) match { case true => (((M * (-1)) + (Y * 2)) + 1); case false => (((M * 1) - SafeMod[Y, 2]) + (-2)) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 10, (-8)]
  val check0 = summon[MainClosedH =:= (-8143)]
