package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0051_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0051_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 14) match { case true => ((U * 3) - 15); case false => ((U * 3) + 4) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, 0] =:= (-238)]
