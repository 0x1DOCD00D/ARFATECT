package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0046_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0046_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 5) + 5), 5] * 3) + 6) + 3)
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= 10]
