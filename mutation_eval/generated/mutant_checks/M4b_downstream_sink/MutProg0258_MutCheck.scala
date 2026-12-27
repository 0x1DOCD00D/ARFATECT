package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0258_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0258_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-4)) match { case true => (U + 6); case false => ((U < 10) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 3] + 11) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-2)] =:= 9318]
