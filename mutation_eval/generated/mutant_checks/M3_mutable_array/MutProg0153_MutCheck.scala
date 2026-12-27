package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0153_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0153_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 6) match { case true => ((U * 3) - 13); case false => ((U * 2) + 6) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, (-3)] =:= 201]
