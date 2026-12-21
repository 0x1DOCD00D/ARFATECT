package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0060_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0060_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 3) + 9), 7] * 2) + 2) + (-3))
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= (-24)]
