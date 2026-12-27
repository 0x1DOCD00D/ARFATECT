package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0081_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0081_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 5) + 8), 5] * 2) + 8) + 4) - 4)
  val refCheck0 = summon[Rtlo[LibRef, 5] =:= (-13)]
