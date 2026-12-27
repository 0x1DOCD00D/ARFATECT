package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0099_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0099_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 2) + 5), 9] * 4) + 0) + 2) - 2)
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= (-3)]
