package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0031_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0031_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 2) + 10), 7] * 3) + 10) + (-3))
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= 62]
