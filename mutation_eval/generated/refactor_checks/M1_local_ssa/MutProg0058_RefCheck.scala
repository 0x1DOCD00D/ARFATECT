package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0058_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0058_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 1) match { case true => ((U * 3) - 9); case false => ((U * 1) + 3) }
  type LibRef[U <: Int] = (LibRefBase[U] + 8) - 8
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= 206]
