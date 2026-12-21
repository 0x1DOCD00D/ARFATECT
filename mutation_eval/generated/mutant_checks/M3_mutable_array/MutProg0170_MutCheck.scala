package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0170_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0170_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 3) + 3), 11] * 2) + 6) + 2)
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= 75]
