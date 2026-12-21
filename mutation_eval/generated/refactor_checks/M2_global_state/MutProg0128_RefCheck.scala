package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0128_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0128_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 5) * 5), 2] - 7) + 4) - 4)
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= (-9289)]
