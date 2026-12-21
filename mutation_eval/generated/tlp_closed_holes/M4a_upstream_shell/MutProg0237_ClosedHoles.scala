package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0237_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U < 4) match { case true => (U + 6); case false => ((U < 21) match { case true => ((U * 3) - 3); case false => (SafeDiv[U, 3] + 14) }) }
  type UpModel[X <: Int] <: Int = X match { case 11 => 120178 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-9)) match { case true => (((M * 3) + (Y * 1)) + 6); case false => (((M * 1) - SafeMod[Y, 5]) + 8) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 11, (-6)]
  val check0 = summon[MainClosedH =:= 120219]
