package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0202_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U > 15) match { case true => ((U * 2) - 12); case false => ((U * 2) + 9) }
  type UpModel[X <: Int] <: Int = X match { case 3 => 15010 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 9) match { case true => (((M * (-1)) + (Y * 1)) + (-2)); case false => (((M * 1) - SafeMod[Y, 2]) + 7) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 3, (-6)]
  val check0 = summon[MainClosedH =:= (-30016)]
