package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0069_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0069_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 3) + 10), 5] * 2) + 7) + 8) - 8)
  val refCheck0 = summon[Rtlo[LibRef, 7] =:= 61]
