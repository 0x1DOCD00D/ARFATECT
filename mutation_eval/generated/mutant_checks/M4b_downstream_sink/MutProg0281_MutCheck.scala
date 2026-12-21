package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0281_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0281_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 6) match { case true => (U + 9); case false => ((U < 12) match { case true => ((U * 3) - 2); case false => (SafeDiv[U, 3] + 14) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 4
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= 49]
