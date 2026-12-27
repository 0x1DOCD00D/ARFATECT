package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0061_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0061_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 3) * 3), 2] - 9) + (-2))
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= 204]
