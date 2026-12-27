package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0092_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0092_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 12) match { case true => ((U * (-2)) - 2); case false => ((U * 1) + 2) }
  type LibMut[U <: Int] = LibMutBase[U] + 1
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= (-110)]
