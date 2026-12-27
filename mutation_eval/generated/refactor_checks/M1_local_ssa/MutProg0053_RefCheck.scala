package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0053_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0053_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 0) match { case true => (U + 2); case false => ((U < 14) match { case true => ((U * 3) - 3); case false => (SafeDiv[U, 3] + 12) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 7) - 7
  val refCheck0 = summon[Rtlo[LibRef, 5] =:= 27]
