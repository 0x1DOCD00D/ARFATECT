package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0116_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0116_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 21) match { case true => ((U * (-2)) - 13); case false => ((U * 3) + 2) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= (-671)]
