package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0201_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U < (-2)) match { case true => (U + 3); case false => ((U < 9) match { case true => ((U * 2) - 6); case false => (SafeDiv[U, 3] + 5) }) }
  type UpModel[X <: Int] <: Int = X match { case 11 => 2027 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 13) match { case true => (((M * 2) + (Y * 2)) + (-6)); case false => (((M * 2) - SafeMod[Y, 5]) + 0) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 11, (-1)]
  val check0 = summon[MainClosedH =:= 1352]
