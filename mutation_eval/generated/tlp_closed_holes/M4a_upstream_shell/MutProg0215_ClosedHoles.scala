package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0215_ClosedHoles:
  type LibV1[U <: Int] = (SafeDiv[((U + 11) * 5), 2] - 3)
  type UpModel[X <: Int] <: Int = X match { case 2 => 15787 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 11) match { case true => (((M * 2) + (Y * 1)) + 4); case false => (((M * 1) - SafeMod[Y, 3]) + (-3)) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 2, (-1)]
  val check0 = summon[MainClosedH =:= 78987]
