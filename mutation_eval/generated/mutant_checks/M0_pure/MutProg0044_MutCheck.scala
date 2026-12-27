package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0044_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0044_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 2) + 11), 7] * 4) + 5) + 2)
  val mutCheck = summon[Rtlo[LibMut, (-1)] =:= (-23)]
