package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0295_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0295_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-4)) match { case true => (U + 9); case false => ((U < 5) match { case true => ((U * 2) - 8); case false => (SafeDiv[U, 2] + 7) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 3) - 3
  val refCheck0 = summon[Rtlo[LibRef, 0] =:= 4741]
