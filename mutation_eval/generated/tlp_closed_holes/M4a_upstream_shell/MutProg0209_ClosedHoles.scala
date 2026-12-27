package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0209_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U > 19) match { case true => ((U * (-2)) - 14); case false => ((U * 2) + 9) }
  type UpModel[X <: Int] <: Int = X match { case 1 => 1911 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 5) match { case true => (((M * 2) + (Y * 2)) + 2); case false => (((M * 2) - SafeMod[Y, 3]) + 0) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 1, (-4)]
  val check0 = summon[MainClosedH =:= (-7671)]
