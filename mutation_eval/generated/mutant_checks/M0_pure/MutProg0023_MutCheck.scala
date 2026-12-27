package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0023_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0023_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 14) * 3), 2] - 9) + (-2))
  val mutCheck = summon[Rtlo[LibMut, 3] =:= 319]
