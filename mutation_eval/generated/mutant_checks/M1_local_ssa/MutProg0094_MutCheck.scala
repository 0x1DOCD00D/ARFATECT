package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0094_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0094_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 5) + 9), 5] * 3) + 8) + (-3))
  val mutCheck = summon[Rtlo[LibMut, 3] =:= 30]
