package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0293_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0293_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 5) match { case true => (U + 3); case false => ((U < 13) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 4] + 3) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 8) - 8
  val refCheck0 = summon[Rtlo[LibRef, 1] =:= 548]
