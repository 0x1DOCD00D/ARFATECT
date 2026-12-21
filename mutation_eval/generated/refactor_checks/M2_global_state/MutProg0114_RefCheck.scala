package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0114_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0114_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 2) + 10), 9] * 2) + 0) + 3) - 3)
  val refCheck0 = summon[Rtlo[LibRef, 1] =:= 108]
