package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0195_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0195_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-1)) match { case true => (U + 2); case false => ((U < 6) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 2] + 4) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-1)] =:= 97]
