package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0095_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0095_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 11) match { case true => ((U * (-2)) - 8); case false => ((U * 1) + 6) }
  type LibRef[U <: Int] = (LibRefBase[U] + 2) - 2
  val refCheck0 = summon[Rtlo[LibRef, (-5)] =:= (-103)]
