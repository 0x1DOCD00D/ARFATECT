package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0236_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U > 11) match { case true => ((U * 3) - 7); case false => ((U * 1) + 7) }
  type UpModel[X <: Int] <: Int = X match { case 7 => 326 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 13) match { case true => (((M * 3) + (Y * (-2))) + (-3)); case false => (((M * 2) - SafeMod[Y, 5]) + 11) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 7, 1]
  val check0 = summon[MainClosedH =:= 2908]
