package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0091_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0091_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 2) match { case true => ((U * 3) - 4); case false => ((U * 3) + 8) }
  type LibMut[U <: Int] = LibMutBase[U] + 3
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= 477]
