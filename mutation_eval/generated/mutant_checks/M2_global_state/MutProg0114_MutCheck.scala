package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0114_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0114_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 2) + 10), 9] * 2) + 0) + 2)
  val mutCheck = summon[Rtlo[LibMut, 1] =:= 108]
