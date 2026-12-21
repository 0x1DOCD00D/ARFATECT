package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0065_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0065_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 3) + 5), 7] * 2) + (-4)) + 6) - 6)
  val refCheck0 = summon[Rtlo[LibRef, 0] =:= 12]
