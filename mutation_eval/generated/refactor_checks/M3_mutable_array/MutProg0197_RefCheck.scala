package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0197_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0197_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 7) * 5), 3] - 9) + 5) - 5)
  val refCheck0 = summon[Rtlo[LibRef, (-2)] =:= 177]
