package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0070_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0070_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 5) + 9), 7] * 4) + (-5)) + 3)
  val mutCheck = summon[Rtlo[LibMut, (-4)] =:= (-6)]
