package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0221_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U > 2) match { case true => ((U * 2) - 3); case false => ((U * 2) + 12) }
  type UpModel[X <: Int] <: Int = X match { case 8 => 2599 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-8)) match { case true => (((M * 2) + (Y * 2)) + (-7)); case false => (((M * 1) - SafeMod[Y, 3]) + 6) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 8, (-1)]
  val check0 = summon[MainClosedH =:= 10381]
