package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0182_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0182_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 12) * 3), 2] - 5) + 3)
  val mutCheck = summon[Rtlo[LibMut, (-4)] =:= 162]
