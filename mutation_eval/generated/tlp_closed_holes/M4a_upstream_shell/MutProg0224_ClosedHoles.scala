package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0224_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U < 2) match { case true => (U + 4); case false => ((U < 9) match { case true => ((U * 3) - 7); case false => (SafeDiv[U, 3] + 7) }) }
  type UpModel[X <: Int] <: Int = X match { case 8 => 165 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-7)) match { case true => (((M * (-1)) + (Y * 2)) + (-7)); case false => (((M * 2) - SafeMod[Y, 3]) + (-5)) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 8, (-6)]
  val check0 = summon[MainClosedH =:= (-81)]
