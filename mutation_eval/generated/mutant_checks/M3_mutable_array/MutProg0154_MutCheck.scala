package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0154_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0154_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 12) match { case true => ((U * 3) - 8); case false => ((U * 1) + 6) }
  type LibMut[U <: Int] = LibMutBase[U] + 3
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= 309]
