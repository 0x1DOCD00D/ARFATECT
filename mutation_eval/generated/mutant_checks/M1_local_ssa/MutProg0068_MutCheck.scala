package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0068_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0068_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 3) + 7), 5] * 2) + 7) + 2)
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= 1]
