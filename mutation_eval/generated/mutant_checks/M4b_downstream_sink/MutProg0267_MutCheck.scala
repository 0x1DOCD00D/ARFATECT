package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0267_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0267_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 0) match { case true => (U + 2); case false => ((U < 12) match { case true => ((U * 3) - 3); case false => (SafeDiv[U, 4] + 14) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= 3930]
