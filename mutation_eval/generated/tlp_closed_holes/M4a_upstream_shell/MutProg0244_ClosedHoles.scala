package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0244_ClosedHoles:
  type LibV1[U <: Int] = (SafeDiv[((U + 9) * 4), 3] - 0)
  type UpModel[X <: Int] <: Int = X match { case 2 => 504 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 12) match { case true => (((M * (-1)) + (Y * 1)) + 6); case false => (((M * 2) - SafeMod[Y, 3]) + 6) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 2, 2]
  val check0 = summon[MainClosedH =:= (-676)]
