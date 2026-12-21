package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0096_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0096_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 2) * 4), 3] - 8) + 3) - 3)
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= 71]
