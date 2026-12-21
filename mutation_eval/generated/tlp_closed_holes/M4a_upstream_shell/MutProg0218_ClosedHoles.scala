package arfatect.mut.ch.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0218_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U < (-3)) match { case true => (U + 3); case false => ((U < 7) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 2] + 8) }) }
  type UpModel[X <: Int] <: Int = X match { case 7 => 938 }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-5)) match { case true => (((M * 3) + (Y * 2)) + (-1)); case false => (((M * 1) - SafeMod[Y, 3]) + 6) }
  type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]
  type MainClosedH = MainOpenH[LibV1, UpModel, 7, (-6)]
  val check0 = summon[MainClosedH =:= 1418]
