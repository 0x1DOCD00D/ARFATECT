package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0232_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U > 24) match { case true => ((U * 3) - 12); case false => ((U * 2) + 1) }
  type UpModel[X <: Int] <: Int = X match { case 4 => 3896 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 11) match { case true => (((M * 3) + (Y * (-2))) + 4); case false => (((M * 2) - SafeMod[Y, 2]) + 0) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 4, 6]
  val check0 = summon[MainClosedH =:= 35020]
