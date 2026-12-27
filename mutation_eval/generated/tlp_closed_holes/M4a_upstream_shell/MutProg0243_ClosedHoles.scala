package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0243_ClosedHoles:
  type LibV1[U <: Int] = (SafeDiv[((U + 8) * 4), 3] - (-3))
  type UpModel[X <: Int] <: Int = X match { case 10 => 3261 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 20) match { case true => (((M * (-1)) + (Y * (-2))) + (-3)); case false => (((M * 2) - SafeMod[Y, 3]) + 5) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 10, (-7)]
  val check0 = summon[MainClosedH =:= (-4350)]
