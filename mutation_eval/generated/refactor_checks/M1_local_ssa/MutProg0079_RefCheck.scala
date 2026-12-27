package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0079_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0079_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 13) * 5), 2] - 9) + 4) - 4)
  val refCheck0 = summon[Rtlo[LibRef, 2] =:= 458]
