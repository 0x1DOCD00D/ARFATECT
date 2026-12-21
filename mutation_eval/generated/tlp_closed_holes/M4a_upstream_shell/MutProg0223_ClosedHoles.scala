package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0223_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U > 10) match { case true => ((U * 3) - 11); case false => ((U * 1) + 11) }
  type UpModel[X <: Int] <: Int = X match { case 10 => 54743 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 13) match { case true => (((M * 3) + (Y * (-2))) + (-6)); case false => (((M * 2) - SafeMod[Y, 2]) + 5) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 10, 7]
  val check0 = summon[MainClosedH =:= 492634]
