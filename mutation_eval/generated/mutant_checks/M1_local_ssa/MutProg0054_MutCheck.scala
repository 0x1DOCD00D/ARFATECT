package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0054_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0054_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 11) match { case true => ((U * 2) - 13); case false => ((U * 2) + 6) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-2)] =:= (-133)]
