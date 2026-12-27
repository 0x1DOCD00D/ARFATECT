package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0045_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0045_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 7) * 5), 3] - 7) + (-2))
  val mutCheck = summon[Rtlo[LibMut, 7] =:= 398]
