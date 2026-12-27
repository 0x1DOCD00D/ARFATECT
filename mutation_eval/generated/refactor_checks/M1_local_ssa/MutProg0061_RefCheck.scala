package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0061_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0061_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 3) * 3), 2] - 9) + 5) - 5)
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 204]
