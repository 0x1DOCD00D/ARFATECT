package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0272_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0272_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 8) match { case true => ((U * (-2)) - 5); case false => ((U * 2) + 8) }
  type LibMut[U <: Int] = LibMutBase[U] + 3
  val mutCheck = summon[Rtlo[LibMut, 7] =:= (-4787)]
