package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0168_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0168_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 14) * 4), 3] - (-5)) + (-2))
  val mutCheck = summon[Rtlo[LibMut, 1] =:= 120]
