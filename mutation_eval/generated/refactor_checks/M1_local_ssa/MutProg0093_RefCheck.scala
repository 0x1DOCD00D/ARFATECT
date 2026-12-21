package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0093_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0093_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 3) match { case true => (U + 6); case false => ((U < 19) match { case true => ((U * 3) - 7); case false => (SafeDiv[U, 2] + 13) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 6) - 6
  val refCheck0 = summon[Rtlo[LibRef, 0] =:= 50]
