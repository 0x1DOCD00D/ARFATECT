package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0128_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0128_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 5) * 5), 2] - 7) + (-2))
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= (-9289)]
