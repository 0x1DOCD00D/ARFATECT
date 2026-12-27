package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0074_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0074_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 5) + 9), 7] * 4) + 10) + (-3))
  val mutCheck = summon[Rtlo[LibMut, (-2)] =:= 24]
