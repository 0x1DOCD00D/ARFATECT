package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0073_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0073_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-1)) match { case true => (U + 9); case false => ((U < 9) match { case true => ((U * 2) - 5); case false => (SafeDiv[U, 2] + 12) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, 7] =:= 78]
