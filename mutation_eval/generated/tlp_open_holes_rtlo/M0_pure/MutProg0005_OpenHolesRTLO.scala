package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0005_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 13) * 3), 3] - (-5))
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 10) match { case true => (((M * (-1)) + (Y * (-2))) + (-4)); case false => (((M * 2) - SafeMod[Y, 2]) + 5) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[265], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-1)] =:= (-285)]
  val rtloCheck1 = summon[Rtlo[LibV1, 7] =:= (-301)]
  val rtloCheck2 = summon[Rtlo[LibV1, 14] =:= (-315)]
