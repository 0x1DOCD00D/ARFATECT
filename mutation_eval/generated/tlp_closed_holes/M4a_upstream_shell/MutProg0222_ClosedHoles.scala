package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0222_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U < (-1)) match { case true => (U + 3); case false => ((U < 15) match { case true => ((U * 3) - 1); case false => (SafeDiv[U, 2] + 7) }) }
  type UpModel[X <: Int] <: Int = X match { case 8 => 711 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-10)) match { case true => (((M * 3) + (Y * 2)) + 4); case false => (((M * 2) - SafeMod[Y, 3]) + 6) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 8, (-5)]
  val check0 = summon[MainClosedH =:= 1080]
