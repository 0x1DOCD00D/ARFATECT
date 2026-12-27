package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0135_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0135_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 3) + 1), 7] * 3) + (-4)) + (-3))
  val mutCheck = summon[Rtlo[LibMut, 4] =:= 35]
