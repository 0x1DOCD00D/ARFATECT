package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0164_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0164_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 2) match { case true => (U + 2); case false => ((U < 10) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 4] + 9) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, 5] =:= 58]
