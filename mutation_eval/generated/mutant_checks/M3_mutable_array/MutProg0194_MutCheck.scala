package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0194_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0194_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 7) match { case true => ((U * 2) - 12); case false => ((U * 2) + 4) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, (-5)] =:= 134]
