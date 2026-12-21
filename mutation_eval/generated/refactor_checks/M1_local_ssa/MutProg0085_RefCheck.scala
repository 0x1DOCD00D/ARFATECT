package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0085_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0085_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 5) * 3), 3] - 3) + 3) - 3)
  val refCheck0 = summon[Rtlo[LibRef, (-2)] =:= 245]
