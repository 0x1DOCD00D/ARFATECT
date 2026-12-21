package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0071_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0071_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 13) * 5), 3] - 9) + 1)
  val mutCheck = summon[Rtlo[LibMut, (-5)] =:= (-1)]
