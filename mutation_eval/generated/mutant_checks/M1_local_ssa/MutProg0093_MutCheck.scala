package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0093_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0093_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 3) match { case true => (U + 6); case false => ((U < 19) match { case true => ((U * 3) - 7); case false => (SafeDiv[U, 2] + 13) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, 0] =:= 50]
