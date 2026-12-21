package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0122_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0122_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 5) + 8), 5] * 3) + 5) + 3)
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= 65]
