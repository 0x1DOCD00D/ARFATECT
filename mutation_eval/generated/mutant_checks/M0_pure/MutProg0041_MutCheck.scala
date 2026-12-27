package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0041_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0041_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 5) + 6), 9] * 2) + 5) + 3)
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= (-30)]
