package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0171_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0171_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 2) + 4), 11] * 2) + 0) + 3)
  val mutCheck = summon[Rtlo[LibMut, (-2)] =:= 40]
