package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0088_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0088_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 4) * 4), 3] - 4) + 3)
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= 117]
