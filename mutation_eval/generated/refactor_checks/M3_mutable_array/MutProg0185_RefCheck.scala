package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0185_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0185_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 6) * 3), 3] - 2) + 5) - 5)
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= 71]
