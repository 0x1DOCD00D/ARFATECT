package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0064_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0064_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 2) + 5), 5] * 4) + 3) + 7) - 7)
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= 9]
