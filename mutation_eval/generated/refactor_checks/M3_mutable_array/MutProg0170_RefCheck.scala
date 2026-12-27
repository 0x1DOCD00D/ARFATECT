package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0170_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0170_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 3) + 3), 11] * 2) + 6) + 2) - 2)
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 75]
