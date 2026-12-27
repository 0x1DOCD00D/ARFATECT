package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0163_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0163_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 9) * 3), 2] - 4) + 2) - 2)
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 106]
