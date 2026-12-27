package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0042_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0042_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 5) * 4), 2] - (-1)) + 1)
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= 781]
