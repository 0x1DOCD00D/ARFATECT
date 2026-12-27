package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0297_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0297_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 3) match { case true => (U + 8); case false => ((U < 18) match { case true => ((U * 2) - 7); case false => (SafeDiv[U, 4] + 7) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 7) - 7
  val refCheck0 = summon[Rtlo[LibRef, (-3)] =:= 890]
