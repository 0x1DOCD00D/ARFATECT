package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0075_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0075_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 12) * 4), 2] - 9) + 1)
  val mutCheck = summon[Rtlo[LibMut, (-5)] =:= 430]
