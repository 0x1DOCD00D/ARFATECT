package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0150_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0150_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 6) match { case true => (U + 7); case false => ((U < 14) match { case true => ((U * 2) - 1); case false => (SafeDiv[U, 3] + 6) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 4
  val mutCheck = summon[Rtlo[LibMut, 0] =:= 66]
