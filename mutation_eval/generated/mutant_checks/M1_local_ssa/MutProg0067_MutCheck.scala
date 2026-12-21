package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0067_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0067_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 4) match { case true => (U + 7); case false => ((U < 19) match { case true => ((U * 3) - 7); case false => (SafeDiv[U, 3] + 14) }) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, (-4)] =:= (-76)]
