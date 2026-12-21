package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0086_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0086_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 2) + 9), 11] * 4) + 4) + 3)
  val mutCheck = summon[Rtlo[LibMut, (-2)] =:= 6]
