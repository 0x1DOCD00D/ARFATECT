package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0146_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0146_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 2) + 4), 11] * 2) + 10) + 6) - 6)
  val refCheck0 = summon[Rtlo[LibRef, (-2)] =:= 18494]
