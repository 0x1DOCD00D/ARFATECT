package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0084_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0084_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 23) match { case true => ((U * (-2)) - 3); case false => ((U * 2) + 2) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-2)] =:= (-290)]
