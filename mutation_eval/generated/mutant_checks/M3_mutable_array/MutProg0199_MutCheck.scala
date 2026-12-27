package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0199_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0199_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 5) + 5), 11] * 2) + 5) + 2)
  val mutCheck = summon[Rtlo[LibMut, (-2)] =:= 58]
