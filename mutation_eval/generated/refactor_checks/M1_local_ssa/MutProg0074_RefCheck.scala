package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0074_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0074_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 5) + 9), 7] * 4) + 10) + 6) - 6)
  val refCheck0 = summon[Rtlo[LibRef, (-2)] =:= 24]
