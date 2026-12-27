package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0126_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0126_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 5) + 1), 7] * 2) + 4) + 2)
  val mutCheck = summon[Rtlo[LibMut, 3] =:= 5160]
