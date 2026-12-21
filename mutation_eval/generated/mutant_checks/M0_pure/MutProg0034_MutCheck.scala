package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0034_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0034_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 12) * 4), 3] - 4) + (-2))
  val mutCheck = summon[Rtlo[LibMut, (-5)] =:= 81]
