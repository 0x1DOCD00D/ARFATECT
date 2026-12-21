package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0134_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0134_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 11) match { case true => ((U * 3) - 14); case false => ((U * 3) + 10) }
  type LibMut[U <: Int] = LibMutBase[U] + 1
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= 1485]
