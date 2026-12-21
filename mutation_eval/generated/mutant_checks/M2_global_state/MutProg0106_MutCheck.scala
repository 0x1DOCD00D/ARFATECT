package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0106_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0106_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 2) + 3), 7] * 2) + (-6)) + (-3))
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= (-740)]
