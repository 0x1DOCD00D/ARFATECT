package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0089_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0089_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 17) match { case true => ((U * 2) - 3); case false => ((U * 2) + 6) }
  type LibMut[U <: Int] = LibMutBase[U] + 1
  val mutCheck = summon[Rtlo[LibMut, (-4)] =:= 419]
