package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0030_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0030_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 2) + 5), 11] * 4) + 6) + 2)
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= 73]
