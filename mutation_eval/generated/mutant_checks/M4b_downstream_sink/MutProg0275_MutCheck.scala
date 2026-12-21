package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0275_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0275_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 0) match { case true => (U + 8); case false => ((U < 9) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 3] + 5) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-5)] =:= 8228]
