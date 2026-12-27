package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0147_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0147_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 2) + 3), 9] * 3) + (-1)) + 3)
  val mutCheck = summon[Rtlo[LibMut, 7] =:= 44]
