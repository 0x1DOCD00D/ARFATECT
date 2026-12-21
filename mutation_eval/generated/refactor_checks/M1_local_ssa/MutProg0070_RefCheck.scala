package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0070_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0070_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 5) + 9), 7] * 4) + (-5)) + 3) - 3)
  val refCheck0 = summon[Rtlo[LibRef, (-4)] =:= (-6)]
