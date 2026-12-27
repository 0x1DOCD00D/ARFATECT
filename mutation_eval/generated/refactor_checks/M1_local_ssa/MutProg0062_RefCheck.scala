package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0062_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0062_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 3) match { case true => ((U * 3) - 2); case false => ((U * 3) + 6) }
  type LibRef[U <: Int] = (LibRefBase[U] + 3) - 3
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= 329]
