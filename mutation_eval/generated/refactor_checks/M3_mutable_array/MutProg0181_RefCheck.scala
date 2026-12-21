package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0181_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0181_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 9) * 5), 3] - (-4)) + 8) - 8)
  val refCheck0 = summon[Rtlo[LibRef, (-2)] =:= 122]
