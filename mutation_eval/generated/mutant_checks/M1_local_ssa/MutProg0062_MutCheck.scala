package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0062_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0062_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 3) match { case true => ((U * 3) - 2); case false => ((U * 3) + 6) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= 329]
