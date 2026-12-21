package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0105_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0105_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 2) + 3), 7] * 2) + (-1)) + (-3))
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= (-663)]
