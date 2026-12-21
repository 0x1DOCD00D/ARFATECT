package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0185_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0185_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 6) * 3), 3] - 2) + (-2))
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= 71]
