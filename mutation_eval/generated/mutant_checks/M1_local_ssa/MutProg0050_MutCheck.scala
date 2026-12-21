package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0050_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0050_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 3) + 4), 7] * 3) + 3) + 2)
  val mutCheck = summon[Rtlo[LibMut, (-5)] =:= 17]
