package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0177_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0177_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-3)) match { case true => (U + 3); case false => ((U < 2) match { case true => ((U * 3) - 2); case false => (SafeDiv[U, 4] + 5) }) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= 38]
