package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0085_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0085_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 5) * 3), 3] - 3) + 3)
  val mutCheck = summon[Rtlo[LibMut, (-2)] =:= 245]
