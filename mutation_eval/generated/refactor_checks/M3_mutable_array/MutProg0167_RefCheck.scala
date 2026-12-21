package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0167_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0167_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 2) * 5), 3] - 4) + 2) - 2)
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 139]
