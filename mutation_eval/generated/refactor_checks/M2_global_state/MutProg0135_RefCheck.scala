package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0135_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0135_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 3) + 1), 7] * 3) + (-4)) + 6) - 6)
  val refCheck0 = summon[Rtlo[LibRef, 4] =:= 35]
