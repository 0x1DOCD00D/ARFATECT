package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0148_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0148_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 8) * 3), 2] - 7) + 6) - 6)
  val refCheck0 = summon[Rtlo[LibRef, 5] =:= 599]
