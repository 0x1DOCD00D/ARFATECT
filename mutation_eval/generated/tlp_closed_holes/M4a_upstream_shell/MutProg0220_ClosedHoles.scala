package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0220_ClosedHoles:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 5), 7] * 3) + 10)
  type UpModel[X <: Int] <: Int = X match { case 11 => 165 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 3) match { case true => (((M * (-1)) + (Y * (-2))) + (-3)); case false => (((M * 1) - SafeMod[Y, 5]) + (-4)) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 11, 5]
  val check0 = summon[MainClosedH =:= (-35)]
