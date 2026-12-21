package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0208_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U < (-4)) match { case true => (U + 4); case false => ((U < 14) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 4] + 3) }) }
  type UpModel[X <: Int] <: Int = X match { case 2 => 558 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-3)) match { case true => (((M * (-1)) + (Y * 1)) + 3); case false => (((M * 2) - SafeMod[Y, 2]) + (-4)) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 2, 4]
  val check0 = summon[MainClosedH =:= (-135)]
