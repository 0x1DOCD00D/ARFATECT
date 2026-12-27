package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0077_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0077_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-2)) match { case true => (U + 9); case false => ((U < 6) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 4] + 13) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 8) - 8
  val refCheck0 = summon[Rtlo[LibRef, (-5)] =:= (-71)]
