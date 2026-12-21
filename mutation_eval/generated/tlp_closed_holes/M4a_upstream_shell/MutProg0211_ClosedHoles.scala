package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0211_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U < 0) match { case true => (U + 5); case false => ((U < 15) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 2] + 13) }) }
  type UpModel[X <: Int] <: Int = X match { case 4 => 1350 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 7) match { case true => (((M * 3) + (Y * 2)) + 5); case false => (((M * 1) - SafeMod[Y, 5]) + (-5)) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 4, (-8)]
  val check0 = summon[MainClosedH =:= 2053]
