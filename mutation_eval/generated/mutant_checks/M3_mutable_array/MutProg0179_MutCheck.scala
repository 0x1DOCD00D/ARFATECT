package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0179_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0179_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 12) * 5), 3] - (-2)) + 1)
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= 211]
