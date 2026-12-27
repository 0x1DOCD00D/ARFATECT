package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0216_ClosedHoles:
  type LibV1[U <: Int] = (SafeDiv[((U + 7) * 3), 2] - 8)
  type UpModel[X <: Int] <: Int = X match { case 6 => 15787 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 13) match { case true => (((M * 2) + (Y * 1)) + 8); case false => (((M * 1) - SafeMod[Y, 5]) + 11) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 6, (-7)]
  val check0 = summon[MainClosedH =:= 47367]
