package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0146_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0146_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 2) + 4), 11] * 2) + 10) + 2)
  val mutCheck = summon[Rtlo[LibMut, (-2)] =:= 18494]
