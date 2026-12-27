package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0247_ClosedHoles:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 3), 11] * 4) + 1)
  type UpModel[X <: Int] <: Int = X match { case 5 => 27985 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-3)) match { case true => (((M * 3) + (Y * 2)) + 4); case false => (((M * 2) - SafeMod[Y, 2]) + 9) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 5, (-2)]
  val check0 = summon[MainClosedH =:= 99]
