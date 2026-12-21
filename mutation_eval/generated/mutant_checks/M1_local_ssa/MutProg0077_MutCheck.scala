package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0077_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0077_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-2)) match { case true => (U + 9); case false => ((U < 6) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 4] + 13) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-5)] =:= (-71)]
