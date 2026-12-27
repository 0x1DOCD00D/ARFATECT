package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0279_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0279_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > (-2)) match { case true => ((U * 2) - 1); case false => ((U * 3) + 7) }
  type LibMut[U <: Int] = LibMutBase[U] + 1
  val mutCheck = summon[Rtlo[LibMut, (-5)] =:= 10698]
