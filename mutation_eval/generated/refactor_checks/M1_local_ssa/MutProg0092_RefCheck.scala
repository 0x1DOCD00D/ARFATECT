package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0092_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0092_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 12) match { case true => ((U * (-2)) - 2); case false => ((U * 1) + 2) }
  type LibRef[U <: Int] = (LibRefBase[U] + 7) - 7
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= (-110)]
