package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0091_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0091_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 2) match { case true => ((U * 3) - 4); case false => ((U * 3) + 8) }
  type LibRef[U <: Int] = (LibRefBase[U] + 6) - 6
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 477]
