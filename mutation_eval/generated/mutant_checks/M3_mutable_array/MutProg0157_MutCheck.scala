package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0157_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0157_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 2) + 10), 9] * 4) + (-5)) + 3)
  val mutCheck = summon[Rtlo[LibMut, 5] =:= 66]
