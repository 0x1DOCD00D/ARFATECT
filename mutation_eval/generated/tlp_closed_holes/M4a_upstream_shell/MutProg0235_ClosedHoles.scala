package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0235_ClosedHoles:
  type LibV1[U <: Int] = (SafeDiv[((U + 2) * 5), 2] - 7)
  type UpModel[X <: Int] <: Int = X match { case 10 => 461 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 20) match { case true => (((M * 2) + (Y * 2)) + 4); case false => (((M * 2) - SafeMod[Y, 2]) + 0) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 10, 0]
  val check0 = summon[MainClosedH =:= 2304]
