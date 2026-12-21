package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0087_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0087_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 4) match { case true => ((U * (-2)) - 7); case false => ((U * 1) + 11) }
  type LibRef[U <: Int] = (LibRefBase[U] + 6) - 6
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= (-305)]
