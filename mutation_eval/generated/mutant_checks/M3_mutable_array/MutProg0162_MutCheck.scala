package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0162_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0162_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 1) match { case true => (U + 7); case false => ((U < 8) match { case true => ((U * 2) - 7); case false => (SafeDiv[U, 4] + 11) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 4
  val mutCheck = summon[Rtlo[LibMut, 7] =:= 87]
