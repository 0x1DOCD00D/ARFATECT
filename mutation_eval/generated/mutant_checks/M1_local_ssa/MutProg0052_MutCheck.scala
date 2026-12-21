package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0052_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0052_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 10) * 5), 2] - 4) + 3)
  val mutCheck = summon[Rtlo[LibMut, 2] =:= 723]
