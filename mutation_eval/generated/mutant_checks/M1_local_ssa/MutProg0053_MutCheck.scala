package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0053_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0053_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 0) match { case true => (U + 2); case false => ((U < 14) match { case true => ((U * 3) - 3); case false => (SafeDiv[U, 3] + 12) }) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, 5] =:= 27]
