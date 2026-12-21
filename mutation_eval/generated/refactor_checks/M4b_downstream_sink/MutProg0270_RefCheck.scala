package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0270_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0270_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 5) match { case true => (U + 7); case false => ((U < 16) match { case true => ((U * 2) - 7); case false => (SafeDiv[U, 2] + 11) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 4) - 4
  val refCheck0 = summon[Rtlo[LibRef, (-4)] =:= 5021]
