package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0281_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0281_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 6) match { case true => (U + 9); case false => ((U < 12) match { case true => ((U * 3) - 2); case false => (SafeDiv[U, 3] + 14) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 7) - 7
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 49]
