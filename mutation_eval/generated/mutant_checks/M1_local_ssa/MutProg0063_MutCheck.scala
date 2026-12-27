package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0063_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0063_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 3) + 3), 9] * 2) + 2) + (-3))
  val mutCheck = summon[Rtlo[LibMut, (-1)] =:= 14]
