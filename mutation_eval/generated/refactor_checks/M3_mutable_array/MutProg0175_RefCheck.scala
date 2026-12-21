package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0175_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0175_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 7) * 3), 2] - 6) + 6) - 6)
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 169]
