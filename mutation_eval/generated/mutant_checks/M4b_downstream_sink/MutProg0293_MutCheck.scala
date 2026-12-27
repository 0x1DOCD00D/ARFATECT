package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0293_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0293_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 5) match { case true => (U + 3); case false => ((U < 13) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 4] + 3) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 4
  val mutCheck = summon[Rtlo[LibMut, 1] =:= 548]
