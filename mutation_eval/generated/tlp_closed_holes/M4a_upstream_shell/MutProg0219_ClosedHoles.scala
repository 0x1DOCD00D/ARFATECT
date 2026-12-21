package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0219_ClosedHoles:
  type LibV1[U <: Int] = (SafeDiv[((U + 14) * 3), 3] - (-5))
  type UpModel[X <: Int] <: Int = X match { case 6 => 5486 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 9) match { case true => (((M * 2) + (Y * 2)) + (-5)); case false => (((M * 1) - SafeMod[Y, 3]) + 7) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 6, (-8)]
  val check0 = summon[MainClosedH =:= 10989]
