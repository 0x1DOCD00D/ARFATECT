package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0159_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0159_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 3) + 2), 9] * 4) + 3) + 2)
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= 45]
