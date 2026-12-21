package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0051_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0051_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 14) match { case true => ((U * 3) - 15); case false => ((U * 3) + 4) }
  type LibRef[U <: Int] = (LibRefBase[U] + 8) - 8
  val refCheck0 = summon[Rtlo[LibRef, 0] =:= (-238)]
