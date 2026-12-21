package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0087_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0087_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 4) match { case true => ((U * (-2)) - 7); case false => ((U * 1) + 11) }
  type LibMut[U <: Int] = LibMutBase[U] + 3
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= (-305)]
