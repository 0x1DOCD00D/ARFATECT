package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0058_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0058_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 1) match { case true => ((U * 3) - 9); case false => ((U * 1) + 3) }
  type LibMut[U <: Int] = LibMutBase[U] + 3
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= 206]
