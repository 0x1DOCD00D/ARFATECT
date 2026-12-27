package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0067_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0067_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 4) match { case true => (U + 7); case false => ((U < 19) match { case true => ((U * 3) - 7); case false => (SafeDiv[U, 3] + 14) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 8) - 8
  val refCheck0 = summon[Rtlo[LibRef, (-4)] =:= (-76)]
