package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0179_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0179_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 12) * 5), 3] - (-2)) + 4) - 4)
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 211]
