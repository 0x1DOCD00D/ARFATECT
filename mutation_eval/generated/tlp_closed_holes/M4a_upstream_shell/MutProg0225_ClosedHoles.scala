package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0225_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U > 10) match { case true => ((U * (-2)) - 10); case false => ((U * 2) + 12) }
  type UpModel[X <: Int] <: Int = X match { case 12 => 51750 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 11) match { case true => (((M * 2) + (Y * 1)) + (-4)); case false => (((M * 2) - SafeMod[Y, 3]) + (-5)) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 12, (-3)]
  val check0 = summon[MainClosedH =:= (-207025)]
