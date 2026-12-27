package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0287_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0287_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 4) match { case true => (U + 7); case false => ((U < 22) match { case true => ((U * 2) - 9); case false => (SafeDiv[U, 2] + 7) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 7) - 7
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 1480]
