package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0126_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0126_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 5) + 1), 7] * 2) + 4) + 6) - 6)
  val refCheck0 = summon[Rtlo[LibRef, 3] =:= 5160]
