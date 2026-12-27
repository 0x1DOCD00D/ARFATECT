package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0197_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0197_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 7) * 5), 3] - 9) + 3)
  val mutCheck = summon[Rtlo[LibMut, (-2)] =:= 177]
