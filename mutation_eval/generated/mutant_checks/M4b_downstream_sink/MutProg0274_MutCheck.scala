package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0274_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0274_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 25) match { case true => ((U * (-2)) - 5); case false => ((U * 3) + 7) }
  type LibMut[U <: Int] = LibMutBase[U] + 3
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= (-2435)]
