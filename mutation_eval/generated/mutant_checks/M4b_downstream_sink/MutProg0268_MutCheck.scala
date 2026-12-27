package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0268_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0268_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 11) match { case true => ((U * 3) - 5); case false => ((U * 1) + 10) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, 3] =:= 5922]
