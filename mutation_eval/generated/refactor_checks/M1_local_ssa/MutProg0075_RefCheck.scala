package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0075_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0075_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 12) * 4), 2] - 9) + 7) - 7)
  val refCheck0 = summon[Rtlo[LibRef, (-5)] =:= 430]
