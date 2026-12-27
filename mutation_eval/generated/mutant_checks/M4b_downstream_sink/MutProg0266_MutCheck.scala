package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0266_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0266_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 5) match { case true => ((U * 2) - 11); case false => ((U * 2) + 10) }
  type LibMut[U <: Int] = LibMutBase[U] + 1
  val mutCheck = summon[Rtlo[LibMut, 4] =:= (-175)]
