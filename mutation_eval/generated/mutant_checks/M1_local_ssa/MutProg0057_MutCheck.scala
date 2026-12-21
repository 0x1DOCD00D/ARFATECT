package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0057_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0057_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-1)) match { case true => (U + 10); case false => ((U < 11) match { case true => ((U * 3) - 6); case false => (SafeDiv[U, 3] + 8) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, 10] =:= 86]
