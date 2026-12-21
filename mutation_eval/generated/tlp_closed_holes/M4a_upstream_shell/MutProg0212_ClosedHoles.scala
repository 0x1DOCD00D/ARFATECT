package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0212_ClosedHoles:
  type LibV1[U <: Int] = (SafeDiv[((U + 5) * 4), 2] - 8)
  type UpModel[X <: Int] <: Int = X match { case 5 => 715 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-10)) match { case true => (((M * 2) + (Y * (-2))) + 6); case false => (((M * 2) - SafeMod[Y, 5]) + 9) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 5, (-7)]
  val check0 = summon[MainClosedH =:= 2884]
