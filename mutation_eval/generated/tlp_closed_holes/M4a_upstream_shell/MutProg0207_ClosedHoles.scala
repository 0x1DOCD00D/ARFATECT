package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0207_ClosedHoles:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 10), 9] * 3) + 0)
  type UpModel[X <: Int] <: Int = X match { case 5 => 1297 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-10)) match { case true => (((M * 3) + (Y * 1)) + (-3)); case false => (((M * 1) - SafeMod[Y, 3]) + (-4)) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 5, (-1)]
  val check0 = summon[MainClosedH =:= 32]
