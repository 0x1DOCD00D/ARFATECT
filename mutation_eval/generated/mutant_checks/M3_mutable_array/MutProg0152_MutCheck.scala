package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0152_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0152_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 4) match { case true => (U + 3); case false => ((U < 15) match { case true => ((U * 2) - 6); case false => (SafeDiv[U, 3] + 13) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-2)] =:= 79]
