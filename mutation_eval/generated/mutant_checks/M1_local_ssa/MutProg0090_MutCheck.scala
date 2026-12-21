package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0090_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0090_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 2) match { case true => (U + 7); case false => ((U < 13) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 3] + 4) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 4
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= 21]
