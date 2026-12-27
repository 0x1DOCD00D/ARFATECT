package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0217_ClosedHoles:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 9), 9] * 2) + (-2))
  type UpModel[X <: Int] <: Int = X match { case 6 => 860 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-9)) match { case true => (((M * 2) + (Y * (-2))) + (-7)); case false => (((M * 2) - SafeMod[Y, 3]) + (-2)) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 6, (-7)]
  val check0 = summon[MainClosedH =:= 31]
