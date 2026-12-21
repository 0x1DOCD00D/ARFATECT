package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0186_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0186_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 13) * 5), 3] - 4) + (-2))
  val mutCheck = summon[Rtlo[LibMut, (-1)] =:= 169]
