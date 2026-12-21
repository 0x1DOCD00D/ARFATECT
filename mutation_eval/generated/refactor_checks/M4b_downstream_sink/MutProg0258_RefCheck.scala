package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0258_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0258_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-4)) match { case true => (U + 6); case false => ((U < 10) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 3] + 11) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 5) - 5
  val refCheck0 = summon[Rtlo[LibRef, (-2)] =:= 9318]
