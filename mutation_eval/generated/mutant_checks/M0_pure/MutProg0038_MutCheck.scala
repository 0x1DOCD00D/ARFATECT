package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0038_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0038_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 3) * 3), 3] - 4) + 1)
  val mutCheck = summon[Rtlo[LibMut, 0] =:= (-34)]
