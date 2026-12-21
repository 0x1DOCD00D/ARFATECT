package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0248_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U > 2) match { case true => ((U * 3) - 1); case false => ((U * 1) + 6) }
  type UpModel[X <: Int] <: Int = X match { case 5 => 4060 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 17) match { case true => (((M * 2) + (Y * 2)) + (-6)); case false => (((M * 1) - SafeMod[Y, 5]) + (-3)) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 5, (-8)]
  val check0 = summon[MainClosedH =:= 24336]
