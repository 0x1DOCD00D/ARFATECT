package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0165_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0165_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 3) + 7), 5] * 2) + (-5)) + 3)
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= 49]
