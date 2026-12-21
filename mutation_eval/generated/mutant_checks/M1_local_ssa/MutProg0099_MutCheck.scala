package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0099_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0099_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 2) + 5), 9] * 4) + 0) + 2)
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= (-3)]
