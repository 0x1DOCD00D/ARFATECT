package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0127_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0127_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 3) + 4), 11] * 4) + 0) + 9) - 9)
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= 1387]
