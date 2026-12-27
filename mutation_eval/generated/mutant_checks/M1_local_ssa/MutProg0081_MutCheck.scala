package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0081_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0081_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 5) + 8), 5] * 2) + 8) + (-3))
  val mutCheck = summon[Rtlo[LibMut, 5] =:= (-13)]
