package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0168_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0168_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 14) * 4), 3] - (-5)) + 7) - 7)
  val refCheck0 = summon[Rtlo[LibRef, 1] =:= 120]
