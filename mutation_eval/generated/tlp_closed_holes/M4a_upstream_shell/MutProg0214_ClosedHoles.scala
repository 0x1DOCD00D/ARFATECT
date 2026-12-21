package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0214_ClosedHoles:
  type LibV1[U <: Int] = (SafeDiv[((U + 10) * 5), 2] - 8)
  type UpModel[X <: Int] <: Int = X match { case 9 => 100988 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 0) match { case true => (((M * 2) + (Y * 1)) + (-2)); case false => (((M * 2) - SafeMod[Y, 3]) + 1) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 9, 0]
  val check0 = summon[MainClosedH =:= 504972]
