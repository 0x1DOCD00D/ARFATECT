package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0117_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0117_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 10) * 5), 3] - (-3)) + (-2))
  val mutCheck = summon[Rtlo[LibMut, (-4)] =:= (-13718)]
