package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0021_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0021_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 5) + 3), 11] * 2) + 8) + 2)
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= 29]
