package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0234_ClosedHoles:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 2), 7] * 4) + (-3))
  type UpModel[X <: Int] <: Int = X match { case 12 => 322 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 12) match { case true => (((M * (-1)) + (Y * 1)) + 7); case false => (((M * 1) - SafeMod[Y, 5]) + 5) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 12, (-7)]
  val check0 = summon[MainClosedH =:= 12]
