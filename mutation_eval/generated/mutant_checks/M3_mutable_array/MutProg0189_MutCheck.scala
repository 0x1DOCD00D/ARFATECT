package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0189_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0189_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 0) match { case true => (U + 2); case false => ((U < 14) match { case true => ((U * 3) - 2); case false => (SafeDiv[U, 4] + 10) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 4
  val mutCheck = summon[Rtlo[LibMut, (-3)] =:= 48]
