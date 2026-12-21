package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0175_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0175_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 7) * 3), 2] - 6) + 3)
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= 169]
