package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0182_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0182_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 12) * 3), 2] - 5) + 7) - 7)
  val refCheck0 = summon[Rtlo[LibRef, (-4)] =:= 162]
