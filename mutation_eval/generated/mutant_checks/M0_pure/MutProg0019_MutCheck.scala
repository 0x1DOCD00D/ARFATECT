package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0019_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0019_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 2) + 5), 7] * 4) + (-4)) + 3)
  val mutCheck = summon[Rtlo[LibMut, 5] =:= 21]
