package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0049_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0049_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 3) + 10), 9] * 4) + (-5)) + (-3))
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= (-18)]
