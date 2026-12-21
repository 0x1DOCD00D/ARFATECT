package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0270_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0270_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 5) match { case true => (U + 7); case false => ((U < 16) match { case true => ((U * 2) - 7); case false => (SafeDiv[U, 2] + 11) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-4)] =:= 5021]
