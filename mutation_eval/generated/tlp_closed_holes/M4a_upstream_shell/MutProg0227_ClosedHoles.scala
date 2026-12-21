package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0227_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U > 25) match { case true => ((U * 2) - 12); case false => ((U * 3) + 6) }
  type UpModel[X <: Int] <: Int = X match { case 9 => 30074 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-8)) match { case true => (((M * (-1)) + (Y * 1)) + (-3)); case false => (((M * 2) - SafeMod[Y, 5]) + 6) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 9, (-7)]
  val check0 = summon[MainClosedH =:= (-60146)]
