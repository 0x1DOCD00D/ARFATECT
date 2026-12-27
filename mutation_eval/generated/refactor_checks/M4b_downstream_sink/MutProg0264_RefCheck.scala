package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0264_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0264_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-4)) match { case true => (U + 3); case false => ((U < 10) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 3] + 13) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 9) - 9
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 3490]
