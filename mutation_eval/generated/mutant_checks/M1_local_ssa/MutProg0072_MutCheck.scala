package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0072_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0072_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 4) match { case true => (U + 7); case false => ((U < 13) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 4] + 8) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-1)] =:= 37]
