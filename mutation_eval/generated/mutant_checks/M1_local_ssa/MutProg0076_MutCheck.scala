package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0076_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0076_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 5) + 9), 7] * 2) + 7) + (-3))
  val mutCheck = summon[Rtlo[LibMut, 5] =:= 19]
