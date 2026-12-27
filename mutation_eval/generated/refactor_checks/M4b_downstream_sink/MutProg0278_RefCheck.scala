package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0278_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0278_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-2)) match { case true => (U + 5); case false => ((U < 6) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 2] + 13) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 3) - 3
  val refCheck0 = summon[Rtlo[LibRef, 3] =:= 4097]
