package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0190_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0190_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 3) * 5), 3] - (-5)) + 1)
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= 178]
