package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0226_ClosedHoles:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 3), 5] * 4) + 2)
  type UpModel[X <: Int] <: Int = X match { case 8 => 30004 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 18) match { case true => (((M * 2) + (Y * 2)) + (-4)); case false => (((M * 2) - SafeMod[Y, 5]) + 5) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 8, 1]
  val check0 = summon[MainClosedH =:= 16]
