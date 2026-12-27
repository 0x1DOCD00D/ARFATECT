package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0015_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0015_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 2) + 4), 9] * 3) + (-5)) + (-3))
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= 6]
