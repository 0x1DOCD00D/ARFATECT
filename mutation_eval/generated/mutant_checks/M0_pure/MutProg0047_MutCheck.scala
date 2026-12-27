package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0047_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0047_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 6) * 3), 2] - 2) + 1)
  val mutCheck = summon[Rtlo[LibMut, 0] =:= (-432)]
