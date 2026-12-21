package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0119_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0119_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > (-2)) match { case true => ((U * 2) - 15); case false => ((U * 1) + 6) }
  type LibMut[U <: Int] = LibMutBase[U] + 1
  val mutCheck = summon[Rtlo[LibMut, (-5)] =:= 619]
