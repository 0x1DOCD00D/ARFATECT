package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0167_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0167_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 2) * 5), 3] - 4) + 1)
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= 139]
