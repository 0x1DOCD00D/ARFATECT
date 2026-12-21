package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0120_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0120_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 7) * 5), 3] - (-4)) + (-2))
  val mutCheck = summon[Rtlo[LibMut, 7] =:= (-33057)]
