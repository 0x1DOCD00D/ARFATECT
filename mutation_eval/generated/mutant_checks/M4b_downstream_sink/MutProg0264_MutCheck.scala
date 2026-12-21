package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0264_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0264_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-4)) match { case true => (U + 3); case false => ((U < 10) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 3] + 13) }) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= 3490]
