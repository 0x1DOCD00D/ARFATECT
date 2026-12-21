package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0137_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0137_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 10) * 4), 2] - (-1)) + (-2))
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= 1190]
