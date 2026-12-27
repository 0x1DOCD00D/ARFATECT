package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0250_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0250_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-1)) match { case true => (U + 8); case false => ((U < 11) match { case true => ((U * 2) - 9); case false => (SafeDiv[U, 4] + 9) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 3) - 3
  val refCheck0 = summon[Rtlo[LibRef, 0] =:= (-1415)]
