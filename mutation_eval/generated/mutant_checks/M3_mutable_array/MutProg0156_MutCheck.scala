package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0156_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0156_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 3) + 1), 7] * 2) + (-3)) + 3)
  val mutCheck = summon[Rtlo[LibMut, (-2)] =:= 46]
