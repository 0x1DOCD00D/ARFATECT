package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0230_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U > 17) match { case true => ((U * 2) - 7); case false => ((U * 3) + 2) }
  type UpModel[X <: Int] <: Int = X match { case 6 => 1801 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 20) match { case true => (((M * 3) + (Y * 2)) + 7); case false => (((M * 2) - SafeMod[Y, 2]) + 7) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 6, (-5)]
  val check0 = summon[MainClosedH =:= 10782]
