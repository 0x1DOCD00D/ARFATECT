package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0005_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0005_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 13) * 3), 3] - (-5)) + 3)
  val mutCheck = summon[Rtlo[LibMut, (-1)] =:= (-285)]
