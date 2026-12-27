package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0086_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0086_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 2) + 9), 11] * 4) + 4) + 8) - 8)
  val refCheck0 = summon[Rtlo[LibRef, (-2)] =:= 6]
