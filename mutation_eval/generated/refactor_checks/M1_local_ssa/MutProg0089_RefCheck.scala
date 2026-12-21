package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0089_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0089_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 17) match { case true => ((U * 2) - 3); case false => ((U * 2) + 6) }
  type LibRef[U <: Int] = (LibRefBase[U] + 5) - 5
  val refCheck0 = summon[Rtlo[LibRef, (-4)] =:= 419]
