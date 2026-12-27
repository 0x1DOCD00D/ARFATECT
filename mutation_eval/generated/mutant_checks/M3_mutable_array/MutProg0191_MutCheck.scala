package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0191_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0191_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 12) * 5), 2] - (-4)) + 1)
  val mutCheck = summon[Rtlo[LibMut, (-2)] =:= 170]
