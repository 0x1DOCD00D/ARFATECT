package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0071_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0071_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 13) * 5), 3] - 9) + 5) - 5)
  val refCheck0 = summon[Rtlo[LibRef, (-5)] =:= (-1)]
