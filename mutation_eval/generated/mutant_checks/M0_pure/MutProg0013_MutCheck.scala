package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0013_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0013_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 8) * 5), 2] - 8) + 1)
  val mutCheck = summon[Rtlo[LibMut, 7] =:= (-10)]
