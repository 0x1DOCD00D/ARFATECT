package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0245_ClosedHoles:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 3), 9] * 2) + 1)
  type UpModel[X <: Int] <: Int = X match { case 6 => 5115 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 8) match { case true => (((M * 2) + (Y * 2)) + 5); case false => (((M * 2) - SafeMod[Y, 3]) + 7) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 6, 1]
  val check0 = summon[MainClosedH =:= 20]
