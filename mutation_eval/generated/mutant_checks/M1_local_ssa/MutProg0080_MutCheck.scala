package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0080_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0080_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 1) match { case true => (U + 10); case false => ((U < 16) match { case true => ((U * 3) - 2); case false => (SafeDiv[U, 3] + 4) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-2)] =:= 33]
