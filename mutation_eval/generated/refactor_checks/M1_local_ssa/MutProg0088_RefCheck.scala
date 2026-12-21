package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0088_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0088_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 4) * 4), 3] - 4) + 7) - 7)
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 117]
