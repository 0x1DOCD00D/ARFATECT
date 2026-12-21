package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0190_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0190_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 3) * 5), 3] - (-5)) + 2) - 2)
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 178]
