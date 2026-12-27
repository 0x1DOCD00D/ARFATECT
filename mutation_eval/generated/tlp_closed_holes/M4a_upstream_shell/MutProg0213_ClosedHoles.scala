package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0213_ClosedHoles:
  type LibV1[U <: Int] = (SafeDiv[((U + 10) * 3), 2] - (-3))
  type UpModel[X <: Int] <: Int = X match { case 12 => 7516 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 8) match { case true => (((M * (-1)) + (Y * 1)) + 5); case false => (((M * 1) - SafeMod[Y, 3]) + (-2)) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 12, 3]
  val check0 = summon[MainClosedH =:= (-11284)]
