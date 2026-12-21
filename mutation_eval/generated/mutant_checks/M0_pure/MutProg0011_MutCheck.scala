package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0011_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0011_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 4) * 4), 2] - 5) + 3)
  val mutCheck = summon[Rtlo[LibMut, 6] =:= 1038]
