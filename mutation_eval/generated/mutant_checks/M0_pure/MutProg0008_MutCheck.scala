package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0008_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0008_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 5) + 8), 5] * 3) + (-1)) + 2)
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= 13]
