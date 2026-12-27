package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0231_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U < (-2)) match { case true => (U + 6); case false => ((U < 10) match { case true => ((U * 3) - 7); case false => (SafeDiv[U, 4] + 13) }) }
  type UpModel[X <: Int] <: Int = X match { case 9 => 1740 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-2)) match { case true => (((M * 3) + (Y * 1)) + 6); case false => (((M * 1) - SafeMod[Y, 5]) + 4) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 9, 1]
  val check0 = summon[MainClosedH =:= 1351]
