package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0298_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0298_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 5) match { case true => (U + 4); case false => ((U < 23) match { case true => ((U * 2) - 5); case false => (SafeDiv[U, 4] + 9) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 2) - 2
  val refCheck0 = summon[Rtlo[LibRef, (-5)] =:= 2951]
