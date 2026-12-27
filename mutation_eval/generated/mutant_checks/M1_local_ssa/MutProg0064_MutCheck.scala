package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0064_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0064_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 2) + 5), 5] * 4) + 3) + 2)
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= 9]
